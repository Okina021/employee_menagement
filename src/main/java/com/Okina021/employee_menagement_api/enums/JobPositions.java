package com.Okina021.employee_menagement_api.enums;

public enum JobPositions {
    BACKEND_DEVELOPER("Backend Developer"),
    FULLSTACK_DEVELOPER("Fullstack Developer"),
    SOFTWARE_ENGINEER("Software Engineer"),
    QA_ANALYST("QA Analyst"),
    DEVOPS_ENGINEER("DevOps Engineer"),
    TECH_SUPPORT_ANALYST("Tech Support Analyst"),
    PRODUCT_OWNER("Product Owner"),
    SCRUM_MASTER("Scrum Master"),
    TECH_LEAD("Tech Lead"),
    UX_UI_DESIGNER("UX/UI Designer");

    private String position;

    JobPositions(String position) {
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public static JobPositions getPosition(String position) {
        for (JobPositions p : JobPositions.values()) {
            if (p.getPosition().equalsIgnoreCase(position)) {
                return p;
            }
        }
        return null;
    }
}
