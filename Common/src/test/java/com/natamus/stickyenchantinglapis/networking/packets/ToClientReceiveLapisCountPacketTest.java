package com.natamus.stickyenchantinglapis.networking.packets;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ToClientReceiveLapisCountPacketTest {

    @Test
    public void testDecodeWithTruncatedBuffer() {
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        buf.writeInt(1);
        buf.writeInt(2); // only 8 bytes instead of 16

        Assertions.assertDoesNotThrow(() -> {
            ToClientReceiveLapisCountPacket packet = ToClientReceiveLapisCountPacket.decode(buf);
            Assertions.assertNotNull(packet);
        });
    }
}

