package SystemDesign.ParkingLotSystemDesign.model;

import SystemDesign.ParkingLotSystemDesign.enums.GateType;

public class EntryGate extends Gate{
    @Override
    public GateType getType() {
        return null;
    }
    public String getId() {
        return super.getId();
    }

    public EntryGate(String id) {
        super(id);
    }
}
