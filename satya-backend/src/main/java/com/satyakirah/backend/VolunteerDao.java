package com.satyakirah.backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VolunteerDao {

    public void insert(Volunteer v) throws SQLException {
        String sql = "INSERT INTO volunteers " +
                "(name, phone, email, city, state, age, areas, availability, policy, freedom_of_speech, hindu_rashtra, restrictions, nation_or_religion, why) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, v.getName());
            ps.setString(2, v.getPhone());
            ps.setString(3, v.getEmail());
            ps.setString(4, v.getCity());
            ps.setString(5, v.getState());

            if (v.getAge() != null) {
                ps.setInt(6, v.getAge());
            } else {
                ps.setNull(6, java.sql.Types.INTEGER);
            }

            ps.setString(7, v.getAreas());
            ps.setString(8, v.getAvailability());
            ps.setString(9, v.getPolicy());
            ps.setString(10, v.getFreedomOfSpeech());
            ps.setString(11, v.getHinduRashtra());
            ps.setString(12, v.getRestrictions());
            ps.setString(13, v.getNationOrReligion());
            ps.setString(14, v.getWhy());

            ps.executeUpdate();
        }
    }

    public List<Volunteer> findAll() throws SQLException {
        String sql = "SELECT * FROM volunteers ORDER BY submitted_at DESC";
        List<Volunteer> result = new ArrayList<>();

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Volunteer v = new Volunteer();
                v.setId(rs.getInt("id"));
                v.setName(rs.getString("name"));
                v.setPhone(rs.getString("phone"));
                v.setEmail(rs.getString("email"));
                v.setCity(rs.getString("city"));
                v.setState(rs.getString("state"));
                int age = rs.getInt("age");
                v.setAge(rs.wasNull() ? null : age);
                v.setAreas(rs.getString("areas"));
                v.setAvailability(rs.getString("availability"));
                v.setPolicy(rs.getString("policy"));
                v.setFreedomOfSpeech(rs.getString("freedom_of_speech"));
                v.setHinduRashtra(rs.getString("hindu_rashtra"));
                v.setRestrictions(rs.getString("restrictions"));
                v.setNationOrReligion(rs.getString("nation_or_religion"));
                v.setWhy(rs.getString("why"));
                v.setSubmittedAt(String.valueOf(rs.getTimestamp("submitted_at")));
                result.add(v);
            }
        }
        return result;
    }

    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM volunteers";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }
}
