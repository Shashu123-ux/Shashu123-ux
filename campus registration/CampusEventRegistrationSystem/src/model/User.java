package model;

public class User {
    private int userId; private String fullName, email, phone, department, semester, password, securityQuestion, securityAnswer, role;
    public int getUserId() { return userId; } public void setUserId(int v) { userId = v; }
    public String getFullName() { return fullName; } public void setFullName(String v) { fullName = v; }
    public String getEmail() { return email; } public void setEmail(String v) { email = v; }
    public String getPhone() { return phone; } public void setPhone(String v) { phone = v; }
    public String getDepartment() { return department; } public void setDepartment(String v) { department = v; }
    public String getSemester() { return semester; } public void setSemester(String v) { semester = v; }
    public String getPassword() { return password; } public void setPassword(String v) { password = v; }
    public String getSecurityQuestion() { return securityQuestion; } public void setSecurityQuestion(String v) { securityQuestion = v; }
    public String getSecurityAnswer() { return securityAnswer; } public void setSecurityAnswer(String v) { securityAnswer = v; }
    public String getRole() { return role; } public void setRole(String v) { role = v; }
    @Override public String toString() { return fullName; }
}
