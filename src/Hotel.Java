import java.util.ArrayList;

public class Hotel {

    private ArrayList<Quarto> quartos;
    private ArrayList<Hospede> hospedes;

    public Hotel() {
        quartos = new ArrayList<>();
        hospedes = new ArrayList<>();
    }

    public void cadastrarQuarto(Quarto quarto) {
        quartos.add(quarto);
        System.out.println("Quarto cadastrado com sucesso!");
    }

    public void cadastrarHospede(Hospede hospede) {
        hospedes.add(hospede);
        System.out.println("Hóspede cadastrado com sucesso!");
    }

    public void listarQuartos() {
        if (quartos.isEmpty()) {
            System.out.println("Nenhum quarto cadastrado!");
        } else {
            for (Quarto q : quartos) {
                System.out.println(q);
            }
        }
    }

    public void listarHospedes() {
        if (hospedes.isEmpty()) {
            System.out.println("Nenhum hóspede cadastrado!");
        } else {
            for (Hospede h : hospedes) {
                System.out.println(h);
            }
        }
    }
}
