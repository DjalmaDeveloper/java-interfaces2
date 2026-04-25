package model.services;

import model.entities.Contract;
import model.entities.Installment;

import java.time.LocalDate;

public class ContractService {

    private OnlinePaymentService paymentService;

    public ContractService(OnlinePaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processContract(Contract contract, int months){

        double mensalAmount = contract.getTotalValue() / months;
        for (int i = 1; i <= months; i++){
            double interest = 0.0;
            interest = paymentService.interest(mensalAmount, i);
            double paymentFee = paymentService.paymentFee(interest);
            LocalDate mensalValue = contract.getDate().plusMonths(i);
            contract.addInstallment(new Installment(mensalValue, paymentFee));
        }

    }
}
