
package com.jobconnect;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Email:");
        String email = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        UserDAO dao = new UserDAO();
        User user = dao.loginUser(email, password);

        if (user != null) {

            // CANDIDATE DASHBOARD
            if (user.role.equalsIgnoreCase("CANDIDATE")) {

                boolean running = true;

                while (running) {

                    System.out.println("\n===== CANDIDATE DASHBOARD =====");
                    System.out.println("1. View All Jobs");
                    System.out.println("2. Search Jobs");
                    System.out.println("3. View Job Details");
                    System.out.println("4. Apply for Job");
                    System.out.println("5. View My Applications");
                    System.out.println("6. Logout");

                    System.out.println("Enter your choice:");
                    int choice = sc.nextInt();

                    switch (choice) {

                        case 1: {
                            JobDAO jobDao = new JobDAO();
                            jobDao.viewAllJobs();
                            break;
                        }

                        case 2: {
                            System.out.println("Enter Job Title to Search:");
                            sc.nextLine();

                            String jobTitle = sc.nextLine();

                            JobDAO searchDao = new JobDAO();
                            searchDao.searchJobs(jobTitle);
                            break;
                        }

                        case 3: {
                            System.out.println("Enter Job ID:");
                            int jobId = sc.nextInt();

                            JobDAO detailDao = new JobDAO();
                            detailDao.viewJobById(jobId);
                            break;
                        }

                        case 4: {
                            System.out.println("Enter Job Id:");
                            int applyJobId = sc.nextInt();

                            int candidateId = user.userId;

                            Application application = new Application();
                            application.jobId = applyJobId;
                            application.candidateId = candidateId;
                            application.applicationDate =
                                    java.time.LocalDate.now().toString();
                            application.status = "PENDING";

                            ApplicationDAO appDao = new ApplicationDAO();
                            appDao.applyForJob(application);
                            break;
                        }

                        case 5: {
                            int viewCandidateId = user.userId;

                            ApplicationDAO viewAppDao =
                                    new ApplicationDAO();

                            viewAppDao.viewMyApplications(viewCandidateId);
                            break;
                        }

                        case 6: {
                            System.out.println("Logout Successfully!");
                            running = false;
                            break;
                        }

                        default:
                            System.out.println("Invalid Choice!");
                    }
                }

            }

            // RECRUITER DASHBOARD
            else if (user.role.equalsIgnoreCase("RECRUITER")) {

                boolean running = true;

                while (running) {

                    System.out.println("\n===== RECRUITER DASHBOARD =====");
                    System.out.println("1. Add Job");
                    System.out.println("2. View All Jobs");
                    System.out.println("3. Update Job");
                    System.out.println("4. Delete Job");
                    System.out.println("5. View All Applications");
                    System.out.println("6. Update Application Status");
                    System.out.println("7. Logout");

                    System.out.println("Enter your choice:");
                    int recruiterChoice = sc.nextInt();

                    switch (recruiterChoice) {

                        case 1: {
                            int recruiterId = user.userId;

                            sc.nextLine();

                            System.out.println("Enter Job Title:");
                            String recruiterJobTitle = sc.nextLine();

                            System.out.println("Enter Company Name:");
                            String companyName = sc.nextLine();

                            System.out.println("Enter Location:");
                            String location = sc.nextLine();

                            System.out.println("Enter Salary:");
                            double salary = sc.nextDouble();
                            sc.nextLine();

                            System.out.println("Enter Description:");
                            String description = sc.nextLine();

                            Job job = new Job();
                            job.recruiterId = recruiterId;
                            job.jobTitle = recruiterJobTitle;
                            job.companyName = companyName;
                            job.location = location;
                            job.salary = salary;
                            job.description = description;

                            JobDAO addDao = new JobDAO();
                            addDao.addJob(job);
                            break;
                        }

                        case 2: {
                            JobDAO viewDao = new JobDAO();
                            viewDao.viewAllJobs();
                            break;
                        }

                        case 3: {
                            System.out.println("Enter Job Id:");
                            int updateJobId = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Enter New Job Title:");
                            String updateTitle = sc.nextLine();

                            System.out.println("Enter Company Name:");
                            String updateCompany = sc.nextLine();

                            System.out.println("Enter Location:");
                            String updateLocation = sc.nextLine();

                            System.out.println("Enter Salary:");
                            double updateSalary = sc.nextDouble();
                            sc.nextLine();

                            System.out.println("Enter Description:");
                            String updateDescription = sc.nextLine();

                            JobDAO updateDao = new JobDAO();

                            updateDao.updateJob(
                                    updateJobId,
                                    user.userId,
                                    updateTitle,
                                    updateCompany,
                                    updateLocation,
                                    updateSalary,
                                    updateDescription
                            );
                            break;
                        }

                        case 4: {
                            System.out.println("Enter Job ID to Delete:");
                            int deleteJobId = sc.nextInt();

                            JobDAO deleteDao = new JobDAO();
                            deleteDao.deleteJob(deleteJobId, user.userId);
                            break;
                        }

                        case 5: {
                            ApplicationDAO allAppDao =
                                    new ApplicationDAO();

                            allAppDao.viewAllApplications();
                            break;
                        }

                        case 6: {
                            System.out.println("Enter Application Id:");
                            int applicationId = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Enter New Status:");
                            String status = sc.nextLine();

                            ApplicationDAO statusDao =
                                    new ApplicationDAO();

                            statusDao.updateApplicationStatus(
                                    applicationId, status
                            );
                            break;
                        }

                        case 7: {
                            System.out.println(
                                    "Recruiter Logout Successfully!"
                            );

                            running = false;
                            break;
                        }

                        default:
                            System.out.println("Invalid Choice!");
                    }
                }

            } else {
                System.out.println("Invalid User Role");
            }

        }

        sc.close();
    }
}
