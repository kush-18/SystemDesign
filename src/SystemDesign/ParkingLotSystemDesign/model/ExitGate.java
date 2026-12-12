package SystemDesign.ParkingLotSystemDesign.model;

import SystemDesign.ParkingLotSystemDesign.enums.GateType;

public class ExitGate extends Gate{
    public ExitGate(String id) {
        super(id);
    }

    @Override
    public GateType getType() {
        return GateType.Exit;
    }
    public String getId() {
        return super.getId();
    }
}
