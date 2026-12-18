
package com.sec.complaintmanagement;

public class MLTest {

    public static void main(String[] args) {

        try {
            String complaint =
                    "The university library research facilities are not working";

            String result =
                    ComplaintMLService.classifyComplaint(complaint);

            System.out.println("Complaint: " + complaint);
            System.out.println("Predicted Category: " + result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
