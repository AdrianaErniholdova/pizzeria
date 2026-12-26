package sk.ukf.pizzeria.dto.processing;

import sk.ukf.pizzeria.dto.order.OrderDto;

import java.util.List;

public class CourierBoardDto {

    private List<OrderDto> available;
    private List<OrderDto> mine;

    public CourierBoardDto(List<OrderDto> available, List<OrderDto> mine) {
        this.available = available;
        this.mine = mine;
    }

    public List<OrderDto> getAvailable() {
        return available;
    }

    public void setAvailable(List<OrderDto> available) {
        this.available = available;
    }

    public List<OrderDto> getMine() {
        return mine;
    }

    public void setMine(List<OrderDto> mine) {
        this.mine = mine;
    }
}
