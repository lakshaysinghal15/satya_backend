package com.satyakirah.backend;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/volunteers")
public class VolunteerServlet extends HttpServlet {

    private final VolunteerDao dao = new VolunteerDao();

    // Change this to your real form's domain before going live, e.g. "https://satyakirah.org"
    private static final String ALLOWED_ORIGIN = "*";

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) {
        addCorsHeaders(resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        addCorsHeaders(resp);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String body = readBody(req);
        JSONObject json;
        try {
            json = new JSONObject(body);
        } catch (Exception e) {
            writeError(resp, 400, "That request body isn't valid JSON.");
            return;
        }

        String name = json.optString("name", "").trim();
        String phone = json.optString("phone", "").trim();
        String email = json.optString("email", "").trim();
        String city = json.optString("city", "").trim();
        String state = json.optString("state", "").trim();
        String availability = json.optString("availability", "").trim();
        String policy = json.optString("policy", "").trim();
        String freedomOfSpeech = json.optString("freedom_of_speech", "").trim();
        String hinduRashtra = json.optString("hindu_rashtra", "").trim();
        String restrictions = json.optString("restrictions", "").trim();
        String nationOrReligion = json.optString("nation_or_religion", "").trim();
        String why = json.optString("why", "").trim();

        if (name.isEmpty() || phone.isEmpty() || city.isEmpty() || state.isEmpty()
                || availability.isEmpty() || policy.isEmpty() || freedomOfSpeech.isEmpty()
                || hinduRashtra.isEmpty() || restrictions.isEmpty() || nationOrReligion.isEmpty()
                || why.isEmpty()) {
            writeError(resp, 400, "Name, phone, city, state, availability, policy, freedom_of_speech, hindu_rashtra, restrictions, nation_or_religion and why are all required.");
            return;
        }
        if (!phone.matches("^[0-9+\\-\\s]{7,15}$")) {
            writeError(resp, 400, "Enter a valid phone number.");
            return;
        }
        if (!email.isEmpty() && !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            writeError(resp, 400, "Enter a valid email.");
            return;
        }

        Volunteer v = new Volunteer();
        v.setName(name);
        v.setPhone(phone);
        v.setEmail(email);
        v.setCity(city);
        v.setState(state);
        v.setAvailability(availability);
        v.setPolicy(policy);
        v.setFreedomOfSpeech(freedomOfSpeech);
        v.setHinduRashtra(hinduRashtra);
        v.setRestrictions(restrictions);
        v.setNationOrReligion(nationOrReligion);
        v.setWhy(why);

        if (json.has("age") && !json.isNull("age")) {
            try {
                v.setAge(json.getInt("age"));
            } catch (Exception ignored) {
                // if age isn't a clean number, just skip it rather than fail the whole signup
            }
        }

        if (json.has("areas")) {
            JSONArray areasArr = json.optJSONArray("areas");
            if (areasArr != null) {
                List<String> areasList = areasArr.toList().stream()
                        .map(String::valueOf)
                        .collect(Collectors.toList());
                v.setAreas(String.join(",", areasList));
            }
        }

        try {
            dao.insert(v);
            int total = dao.count();

            JSONObject result = new JSONObject();
            result.put("status", "ok");
            result.put("volunteerNumber", total);
            resp.setStatus(201);
            resp.getWriter().write(result.toString());

        } catch (SQLException e) {
            writeError(resp, 500, "Couldn't save your details right now. Try again shortly.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        addCorsHeaders(resp);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String mode = req.getParameter("mode"); // ?mode=count or nothing (full list)

        try {
            if ("count".equals(mode)) {
                JSONObject result = new JSONObject();
                result.put("count", dao.count());
                resp.getWriter().write(result.toString());
                return;
            }

            List<Volunteer> volunteers = dao.findAll();
            JSONArray arr = new JSONArray();
            for (Volunteer v : volunteers) {
                JSONObject o = new JSONObject();
                o.put("id", v.getId());
                o.put("name", v.getName());
                o.put("phone", v.getPhone());
                o.put("email", v.getEmail());
                o.put("city", v.getCity());
                o.put("state", v.getState());
                o.put("age", v.getAge());
                o.put("areas", v.getAreas());
                o.put("availability", v.getAvailability());
                o.put("policy", v.getPolicy());
                o.put("freedom_of_speech", v.getFreedomOfSpeech());
                o.put("hindu_rashtra", v.getHinduRashtra());
                o.put("restrictions", v.getRestrictions());
                o.put("nation_or_religion", v.getNationOrReligion());
                o.put("why", v.getWhy());
                o.put("referral", v.getReferral());
                o.put("submittedAt", v.getSubmittedAt());
                arr.put(o);
            }
            resp.getWriter().write(arr.toString());

        } catch (SQLException e) {
            writeError(resp, 500, "Couldn't load volunteers right now.");
        }
    }

    private void addCorsHeaders(HttpServletResponse resp) {
        resp.setHeader("Access-Control-Allow-Origin", ALLOWED_ORIGIN);
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type");
    }

    private void writeError(HttpServletResponse resp, int status, String message) throws IOException {
        resp.setStatus(status);
        JSONObject error = new JSONObject();
        error.put("status", "error");
        error.put("message", message);
        resp.getWriter().write(error.toString());
    }

    private String readBody(HttpServletRequest req) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = req.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        return sb.toString();
    }
}
