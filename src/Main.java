import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();
        int skillcount = sc.nextInt();
        String[] skills = new String[skillcount];

        for (int i = 0; i < skillcount; i++) {
            skills[i] = sc.next();
        }
        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);

        String[] requiredSkills = { "Java", "SQL" };
        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026, requiredSkills);

        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();

        EligibilityChecker checker = new EligibilityChecker();
        boolean eligible = checker.evaluate(candidate, job);

        System.out.println();
        if (eligible) {
            System.out.println("Final Result: ELIGIBLE");
        } else {
            System.out.println("Final Result: NOT ELIGIBLE");
        }

        System.out.println("===========================================");
        sc.close();
    }

}
