//package HospitalMangement__;
//
//import java.util.ArrayList;
//import java.util.Scanner;
//import java.util.regex.Pattern;
//
//// ---------- User Class ----------
//class User {
//    private String username;
//    private String password;
//    private String email;
//    private String phone;
//
//    public User(String username, String password, String email, String phone) {
//        this.username = username;
//        this.password = password;
//        this.email = email;
//        this.phone = phone;
//    }
//
//    public String getUsername() {
//        return username;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public void displayInfo() {
//        System.out.println("\n--- Registration Successful ---");
//        System.out.println("Username: " + username);
//        System.out.println("Email: " + email);
//        System.out.println("Phone: " + phone);
//    }
//}
//
//// ---------- Main Class ----------
//public class demo {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        ArrayList<User> users = new ArrayList<>();
//        boolean exit = false;
//
//        System.out.println("===== Welcome to the Registration System =====");
//
//        while (!exit) {
//            System.out.println("\n1️⃣ Register");
//            System.out.println("2️⃣ Login");
//            System.out.println("3️⃣ Forgot Password");
//            System.out.println("4️⃣ Exit");
//            System.out.print("Choose an option: ");
//            int choice = sc.nextInt();
//            sc.nextLine(); // consume newline
//
//            switch (choice) {
//                case 1:
//                    System.out.println("\n===== Registration Form =====");
//
//                    System.out.print("Enter a Username: ");
//                    String registeredUsername = sc.nextLine();
//
//                    // Check for duplicate username
//                    boolean exists = false;
//                    for (User u : users) {
//                        if (u.getUsername().equalsIgnoreCase(registeredUsername)) {
//                            exists = true;
//                            break;
//                        }
//                    }
//                    if (exists) {
//                        System.out.println("⚠️ Username already taken! Try another one.");
//                        break;
//                    }
//
//                    System.out.print("Enter a Password: ");
//                    String registeredPassword = sc.nextLine();
//
//                    if (registeredPassword.length() < 6) {
//                        System.out.println("⚠️ Password must be at least 6 characters long!");
//                        break;
//                    }
//
//                    System.out.print("Confirm Password: ");
//                    String confirmPassword = sc.nextLine();
//                    if (!registeredPassword.equals(confirmPassword)) {
//                        System.out.println("❌ Passwords do not match!");
//                        break;
//                    }
//
//                    System.out.print("Enter Email: ");
//                    String email = sc.nextLine();
//                    if (!Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", email)) {
//                        System.out.println("⚠️ Invalid email format!");
//                        break;
//                    }
//
//                    System.out.print("Enter Phone Number: ");
//                    String phone = sc.nextLine();
//                    if (!Pattern.matches("\\d{10}", phone)) {
//                        System.out.println("⚠️ Phone number must be 10 digits!");
//                        break;
//                    }
//
//                    // Add new user
//                    User newUser = new User(registeredUsername, registeredPassword, email, phone);
//                    users.add(newUser);
//                    newUser.displayInfo();
//                    break;
//
//                case 2:
//                    System.out.println("\n===== Login Form =====");
//                    System.out.print("Enter Username: ");
//                    String username = sc.nextLine();
//                    System.out.print("Enter Password: ");
//                    String password = sc.nextLine();
//
//                    boolean loggedIn = false;
//                    for (User u : users) {
//                        if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
//                            loggedIn = true;
//                            System.out.println("✅ Login Successful! Welcome, " + username + "!");
//                            break;
//                        }
//                    }
//
//                    if (!loggedIn) {
//                        System.out.println("❌ Invalid Username or Password!");
//                    }
//                    break;
//
//                case 3:
//                    System.out.println("\n===== Forgot Password =====");
//                    System.out.print("Enter your registered email: ");
//                    String inputEmail = sc.nextLine();
//                    boolean found = false;
//
//                    for (User u : users) {
//                        if (u.getEmail().equalsIgnoreCase(inputEmail)) {
//                            found = true;
//                            System.out.print("Enter new password: ");
//                            String newPass = sc.nextLine();
//                            u.setPassword(newPass);
//                            System.out.println("🔑 Password updated successfully!");
//                            break;
//                        }
//                    }
//
//                    if (!found) {
//                        System.out.println("⚠️ Email not found in records!");
//                    }
//                    break;
//
//                case 4:
//                    exit = true;
//                    System.out.println("👋 Exiting... Thank you for using the system!");
//                    break;
//
//                default:
//                    System.out.println("⚠️ Invalid choice! Try again.");
//            }
//        }
//
//        sc.close();
//    }
//}
