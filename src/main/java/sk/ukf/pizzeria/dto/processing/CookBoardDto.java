package sk.ukf.pizzeria.dto.processing;

import sk.ukf.pizzeria.dto.order.OrderDto;

import java.util.List;

public class CookBoardDto {

    private List<OrderDto> newOrders;
    private List<OrderDto> inPreparation;
    private List<OrderDto> ready;

    public CookBoardDto(List<OrderDto> newOrders, List<OrderDto> inPreparation, List<OrderDto> ready) {
        this.newOrders = newOrders;
        this.inPreparation = inPreparation;
        this.ready = ready;
    }

    public List<OrderDto> getNewOrders() {
        return newOrders;
    }

    public void setNewOrders(List<OrderDto> newOrders) {
        this.newOrders = newOrders;
    }

    public List<OrderDto> getInPreparation() {
        return inPreparation;
    }

    public void setInPreparation(List<OrderDto> inPreparation) {
        this.inPreparation = inPreparation;
    }

    public List<OrderDto> getReady() {
        return ready;
    }

    public void setReady(List<OrderDto> ready) {
        this.ready = ready;
    }
}
