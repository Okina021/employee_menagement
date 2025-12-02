package com.Okina021.employee_menagement_api.services;

import com.Okina021.employee_menagement_api.models.Employee;
import com.Okina021.employee_menagement_api.models.Payroll;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PayrollService {

    private static final BigDecimal HOURS_IN_MONTH = new BigDecimal("160");
    private static final BigDecimal EXTRA_PERCENT = new BigDecimal("1.5");

    public Payroll generatePayroll(
            Employee employee,
            int month,
            int year,
            BigDecimal hoursWorked,
            BigDecimal extraHours
    ) {

        Payroll payroll = new Payroll();
        payroll.setEmployee(employee);
        payroll.setMonth(month);
        payroll.setYear(year);

        BigDecimal baseSalary = employee.getSalary();
        payroll.setBaseSalary(baseSalary);
        payroll.setHoursWorked(hoursWorked);
        payroll.setExtraHours(extraHours);

        // valor da hora
        BigDecimal hourRate = baseSalary
                .divide(HOURS_IN_MONTH, 2, RoundingMode.HALF_UP);

        // valor hora extra
        BigDecimal extraHourRate = hourRate
                .multiply(EXTRA_PERCENT)
                .setScale(2, RoundingMode.HALF_UP);

        payroll.setExtraHourRate(extraHourRate);

        // total horas extras
        BigDecimal extraTotal = extraHours
                .multiply(extraHourRate)
                .setScale(2, RoundingMode.HALF_UP);

        // salário bruto
        BigDecimal grossSalary = baseSalary
                .add(extraTotal)
                .setScale(2, RoundingMode.HALF_UP);

        payroll.setGrossSalary(grossSalary);

        // descontos INSS progressivo
        BigDecimal inss = calculateINSS(grossSalary);

        // base IRRF = salário bruto - INSS
        BigDecimal irrfBase = grossSalary
                .subtract(inss)
                .setScale(2, RoundingMode.HALF_UP);

        // desconto IRRF progressivo
        BigDecimal irrf = calculateIRRF(irrfBase);

        // total de descontos
        BigDecimal totalDiscounts = inss.add(irrf).setScale(2, RoundingMode.HALF_UP);
        payroll.setTotalDiscounts(totalDiscounts);

        // salário líquido
        BigDecimal netSalary = grossSalary
                .subtract(totalDiscounts)
                .setScale(2, RoundingMode.HALF_UP);

        payroll.setNetSalary(netSalary);

        return payroll;
    }

    // -------------------------------
    // INSS PROGRESSIVO
    // -------------------------------
    private BigDecimal calculateINSS(BigDecimal salary) {

        BigDecimal total = BigDecimal.ZERO;

        BigDecimal faixa1 = new BigDecimal("1412.00");
        BigDecimal faixa2 = new BigDecimal("2666.68");
        BigDecimal faixa3 = new BigDecimal("4000.03");
        BigDecimal faixa4 = new BigDecimal("7786.02");

        // 7.5%
        if (salary.compareTo(faixa1) > 0) {
            total = total.add(faixa1.multiply(new BigDecimal("0.075")));
        } else {
            return salary.multiply(new BigDecimal("0.075"));
        }

        // 9%
        if (salary.compareTo(faixa2) > 0) {
            total = total.add(faixa2.subtract(faixa1).multiply(new BigDecimal("0.09")));
        } else {
            return total.add(salary.subtract(faixa1).multiply(new BigDecimal("0.09")));
        }

        // 12%
        if (salary.compareTo(faixa3) > 0) {
            total = total.add(faixa3.subtract(faixa2).multiply(new BigDecimal("0.12")));
        } else {
            return total.add(salary.subtract(faixa2).multiply(new BigDecimal("0.12")));
        }

        // 14%
        if (salary.compareTo(faixa4) > 0) {
            total = total.add(faixa4.subtract(faixa3).multiply(new BigDecimal("0.14")));
        } else {
            return total.add(salary.subtract(faixa3).multiply(new BigDecimal("0.14")));
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }

    // -------------------------------
    // IRRF PROGRESSIVO
    // -------------------------------
    private BigDecimal calculateIRRF(BigDecimal base) {

        if (base.compareTo(new BigDecimal("2259.20")) <= 0) {
            return BigDecimal.ZERO;
        }

        else if (base.compareTo(new BigDecimal("2826.65")) <= 0) {
            return base.multiply(new BigDecimal("0.075"))
                    .subtract(new BigDecimal("169.44"));
        }

        else if (base.compareTo(new BigDecimal("3751.05")) <= 0) {
            return base.multiply(new BigDecimal("0.15"))
                    .subtract(new BigDecimal("381.44"));
        }

        else if (base.compareTo(new BigDecimal("4664.68")) <= 0) {
            return base.multiply(new BigDecimal("0.225"))
                    .subtract(new BigDecimal("662.77"));
        }

        else {
            return base.multiply(new BigDecimal("0.275"))
                    .subtract(new BigDecimal("896.00"));
        }
    }
}
