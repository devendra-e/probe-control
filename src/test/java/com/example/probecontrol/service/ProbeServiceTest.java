package com.example.probecontrol.service;

import com.example.probecontrol.model.CommandRequest;
import com.example.probecontrol.model.Direction;
import com.example.probecontrol.model.Probe;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ProbeServiceTest {

    @Test
    void serviceExecutesCommandsSequence() {
        ProbeService svc = new ProbeService();
        CommandRequest req = new CommandRequest();
        req.setStartX(1);
        req.setStartY(1);
        req.setDirection(Direction.NORTH);
        req.setCommands(List.of("MOVE_FORWARD","TURN_RIGHT","MOVE_FORWARD"));
        Probe res = svc.execute(req);
        assertEquals(2, res.getX());
        assertEquals(2, res.getY());
        assertEquals(Direction.EAST, res.getDirection());
    }

    @Test
    void unknownCommandsAreIgnored() {
        ProbeService svc = new ProbeService();
        CommandRequest req = new CommandRequest();
        req.setStartX(0);
        req.setStartY(0);
        req.setDirection(Direction.NORTH);
        req.setCommands(List.of("FLY","MOVE_FORWARD"));
        Probe res = svc.execute(req);
        assertEquals(0, res.getX());
        assertEquals(1, res.getY());
    }
}
