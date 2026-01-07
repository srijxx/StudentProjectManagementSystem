import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProjectDAO {

    // ADD PROJECT
    public static void addProject(Project p) {
        try {
            Connection con = DBUtil.getConnection();

            String sql = "INSERT INTO projects " +
                    "(student_name, title, domain, guide, team_members, description, progress) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.studentName);
            ps.setString(2, p.title);
            ps.setString(3, p.domain);
            ps.setString(4, p.guide);
            ps.setString(5, p.teamMembers);
            ps.setString(6, p.description);
            ps.setInt(7, p.progress);

            ps.executeUpdate();
            System.out.println("Project added successfully!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW PROJECTS
    public static void viewProjects() {
        try {
            Connection con = DBUtil.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM projects");

            System.out.println("\n--- PROJECT LIST ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("domain") + " | " +
                        rs.getInt("progress") + "%"
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH PROJECT
    public static void searchProject(String key) {
        try {
            Connection con = DBUtil.getConnection();

            String sql = "SELECT * FROM projects WHERE student_name LIKE ? OR domain LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + key + "%");
            ps.setString(2, "%" + key + "%");

            ResultSet rs = ps.executeQuery();
            boolean found = false;

            System.out.println("\n--- SEARCH RESULTS ---");
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("domain") + " | " +
                        rs.getInt("progress") + "%"
                );
            }

            if (!found) {
                System.out.println("No matching project found.");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE PROGRESS
    public static void updateProgress(int id, int progress) {
        try {
            Connection con = DBUtil.getConnection();

            String sql = "UPDATE projects SET progress=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, progress);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Progress updated successfully!");
            else
                System.out.println("Project ID not found.");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE DOMAIN
    public static void updateDomain(int id, String domain) {
        try {
            Connection con = DBUtil.getConnection();

            String sql = "UPDATE projects SET domain=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, domain);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Domain updated successfully!");
            else
                System.out.println("Project ID not found.");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE GUIDE
    public static void updateGuide(int id, String guide) {
        try {
            Connection con = DBUtil.getConnection();

            String sql = "UPDATE projects SET guide=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, guide);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Guide updated successfully!");
            else
                System.out.println("Project ID not found.");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE PROJECT
    public static void deleteProject(int id) {
        try {
            Connection con = DBUtil.getConnection();

            String sql = "DELETE FROM projects WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Project deleted successfully!");
            else
                System.out.println("Project ID not found.");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
