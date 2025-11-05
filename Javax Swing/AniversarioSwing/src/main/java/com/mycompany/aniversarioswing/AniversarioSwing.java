package com.mycompany.aniversarioswing;
import javax.swing.*;//importei a classe swing inteira
import java.time.LocalDate;//importei classe LocalDate para as datas serem atuais


public class AniversarioSwing { //denominei de AniversarioSwing 
    
    public static void main(String[] args) {
        // Aqui se inicia a entrada de dados com o dia e mês de seu aniversário
        int diaAniversario = Integer.parseInt(JOptionPane.showInputDialog("Dia do seu aniversário:"));//é pedido o dia de seu aniversário
        int mesAniversario = Integer.parseInt(JOptionPane.showInputDialog("Mês do seu aniversário:"));//e aqui o mês
        
        // Aqui ele ajusta o cálculo para o dia, mês e ano atual
        LocalDate hoje = LocalDate.now();
        int diaHoje = hoje.getDayOfMonth();
        int mesHoje = hoje.getMonthValue();
        int anoHoje = hoje.getYear();
        
        // Aqui é utilizado o If e Else em conjunto com os 6 operadores relacionais
        if (diaAniversario < 1) { // OPERADOR < (menor que)
            JOptionPane.showMessageDialog(null, "Dia deve ser maior que 0!");//é informado que o dia deve ser maior do que 0
            return;
        }
        
        if (diaAniversario > 31) { // OPERADOR > (maior que)
            JOptionPane.showMessageDialog(null, "Dia deve ser menor que 32!");//informa que o dia de seu aniversário deve ser menor que 32
            return;
        }
        
        if (mesAniversario <= 0) { // OPERADOR <= (menor ou igual)
            JOptionPane.showMessageDialog(null, "Mês deve ser maior que 0!");//exibe a mensagem que o mês deve ser maior que 0
            return;
        }
        
        if (mesAniversario >= 13) { // OPERADOR >= (maior ou igual)
            JOptionPane.showMessageDialog(null, "Mês deve ser menor que 13!");//informa que o mês deve ser menor que 13
            return;
        }
        
        // Verifica se é hoje
        if (diaAniversario == diaHoje && mesAniversario == mesHoje) { // OPERADOR == (igual)
            JOptionPane.showMessageDialog(null, "🎉 PARABÉNS! Hoje é seu aniversário! 🎉");//caso seja hoje, ele exibirá essa mensagem no console
            return;
        }
        
        // Calcula dias até o aniversário
        int diasRestantes = 0;
        
        // Se o aniversário já passou este ano
        if (mesAniversario < mesHoje || (mesAniversario == mesHoje && diaAniversario < diaHoje)) {
            // Próximo ano
            int diasAteProximoAno = 365 - hoje.getDayOfYear();
            LocalDate proximoAniversario = LocalDate.of(anoHoje + 1, mesAniversario, diaAniversario);
            diasRestantes = diasAteProximoAno + proximoAniversario.getDayOfYear();
        } else {
            // Este ano
            LocalDate dataAniversario = LocalDate.of(anoHoje, mesAniversario, diaAniversario);
            diasRestantes = dataAniversario.getDayOfYear() - hoje.getDayOfYear();
        }
        
        // Aqui é exibido as mensagens
        String mensagem = "";
        
        if (diasRestantes != 1) { // OPERADOR != (diferente)
            if (diasRestantes <= 7) { // <= (menor ou igual)
                mensagem = "Seu aniversário é em " + diasRestantes + " dias! É esta semana! 🎂";//mensagem que é nessa semana, informando dias restantes
            } else if (diasRestantes <= 30) { // <= (menor ou igual)
                mensagem = "Faltam " + diasRestantes + " dias para seu aniversário!";//informa quantos dias faltam, tendo sido considerado que é igual ou menor que 1 mês
            } else if (diasRestantes <= 90) { // <= (menor ou igual)
                mensagem = "Faltam " + diasRestantes + " dias. Menos de 3 meses!";//informa que falta igual ou menos de 3 meses
            } else {
                mensagem = "Faltam " + diasRestantes + " dias para seu aniversário.";
            }
        } else {
            mensagem = "SEU ANIVERSÁRIO É AMANHÃ! 🎉";//caso seja amanhã, essa será a mensagem exibida 
        }
        
        // Aqui são adicionadas informações extras
        if (diasRestantes > 300) { // > (maior que)
            mensagem += "\nMais de 10 meses pela frente!";
        } else if (diasRestantes > 180) { // > (maior que)
            mensagem += "\nMais de 6 meses para se preparar!";
        }
        
        mensagem += "\n\nHoje: " + diaHoje + "/" + mesHoje + "/" + anoHoje;
        
        JOptionPane.showMessageDialog(null, mensagem);
    }
}