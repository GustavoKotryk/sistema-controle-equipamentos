package service;

import model.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EstoqueService {
    private List<Equipamento> equipamentos;

    public EstoqueService() {
        this.equipamentos = new ArrayList<>();
    }

    public boolean cadastrarEquipamento(String codigo, String nome, int quantidade, double preco, String tipo, double potencia, String tensao) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        Equipamento equipamento;
        if (tipo.equalsIgnoreCase("motor")) {
            equipamento = new MotorEletrico(codigo, nome, quantidade, preco, potencia);
        } else if (tipo.equalsIgnoreCase("painel")) {
            equipamento = new PainelSolar(codigo, nome, quantidade, preco, tensao);
        } else {
            return false;
        }
        equipamentos.add(equipamento);
        return true;
    }

    public List<Equipamento> listarTodos() {
        return new ArrayList<>(equipamentos);
    }

    public List<Equipamento> listarPorTipo(String tipo) {
        List<Equipamento> listaFiltrada = new ArrayList<>();
        for (Equipamento equip : equipamentos) {
            if (tipo.equalsIgnoreCase("motor") && equip instanceof MotorEletrico) {
                listaFiltrada.add(equip);
            } else if (tipo.equalsIgnoreCase("painel") && equip instanceof PainelSolar) {
                listaFiltrada.add(equip);
            }
        }
        return listaFiltrada;
    }

    public Equipamento buscarPorCodigo(String codigo) {
        for (Equipamento equip : equipamentos) {
            if (equip.getCodigo().equalsIgnoreCase(codigo)) {
                return equip;
            }
        }
        return null;
    }

    public boolean removerEquipamento(String codigo) {
        Equipamento equip = buscarPorCodigo(codigo);
        if (equip != null) {
            equipamentos.remove(equip);
            return true;
        }
        return false;
    }

    public boolean movimentarEstoque(String codigo, int quantidade, boolean adicionar) {
        Equipamento equip = buscarPorCodigo(codigo);
        if (equip == null) {
            return false;
        }
        if (adicionar) {
            equip.setQuantidade(equip.getQuantidade() + quantidade);
        } else {
            if (equip.getQuantidade() >= quantidade) {
                equip.setQuantidade(equip.getQuantidade() - quantidade);
            } else {
                return false;
            }
        }
        return true;
    }

    public int getQuantidadeTotal() {
        return equipamentos.stream().mapToInt(Equipamento::getQuantidade).sum();
    }

    public Equipamento getEquipamentoMaiorPreco() {
        return equipamentos.stream()
                .max(Comparator.comparingDouble(Equipamento::getPreco))
                .orElse(null);
    }

    public Equipamento getEquipamentoMaiorQuantidade() {
        return equipamentos.stream()
                .max(Comparator.comparingInt(Equipamento::getQuantidade))
                .orElse(null);
    }

    public List<Equipamento> getEstoqueBaixo(int limite) {
        return equipamentos.stream()
                .filter(e -> e.getQuantidade() < limite)
                .collect(Collectors.toList());
    }

    public List<Equipamento> buscarPorNome(String nomeParcial) {
        return equipamentos.stream()
                .filter(e -> e.getNome().toLowerCase().contains(nomeParcial.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Equipamento> buscarPorPrecoAcimaDe(double precoMinimo) {
        return equipamentos.stream()
                .filter(e -> e.getPreco() > precoMinimo)
                .collect(Collectors.toList());
    }
}