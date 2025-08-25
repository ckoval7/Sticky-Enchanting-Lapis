package com.natamus.stickyenchantinglapis.networking.packets;

import com.natamus.collective.implementations.networking.data.PacketContext;
import com.natamus.collective.implementations.networking.data.Side;
import com.natamus.stickyenchantinglapis.util.ClientUtil;
import com.natamus.stickyenchantinglapis.util.Reference;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class ToClientReceiveLapisCountPacket {
	public static final ResourceLocation CHANNEL = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "to_client_receive_lapis_count_packet");

	private final int lapisCount;
	private final int enchantingTableXPosition;
	private final int enchantingTableYPosition;
	private final int enchantingTableZPosition;

	public ToClientReceiveLapisCountPacket(int lapisCountIn, int enchantingTableXPositionIn, int enchantingTableYPositionIn, int enchantingTableZPositionIn) {
		this.lapisCount = lapisCountIn;
		this.enchantingTableXPosition = enchantingTableXPositionIn;
		this.enchantingTableYPosition = enchantingTableYPositionIn;
		this.enchantingTableZPosition = enchantingTableZPositionIn;
	}

        public static ToClientReceiveLapisCountPacket decode(FriendlyByteBuf buf) {
                int requiredBytes = Integer.BYTES * 4;
                if (buf.readableBytes() < requiredBytes) {
                        System.err.println("[" + Reference.NAME + "] ToClientReceiveLapisCountPacket: expected " + requiredBytes + " bytes but received " + buf.readableBytes());
                        return new ToClientReceiveLapisCountPacket(0, 0, 0, 0);
                }

                if (buf.readableBytes() < Integer.BYTES) {
                        System.err.println("[" + Reference.NAME + "] ToClientReceiveLapisCountPacket: not enough data for lapis count");
                        return new ToClientReceiveLapisCountPacket(0, 0, 0, 0);
                }
                int lapisCountIn = buf.readInt();

                if (buf.readableBytes() < Integer.BYTES) {
                        System.err.println("[" + Reference.NAME + "] ToClientReceiveLapisCountPacket: not enough data for X position");
                        return new ToClientReceiveLapisCountPacket(0, 0, 0, 0);
                }
                int enchantingTableXPosition = buf.readInt();

                if (buf.readableBytes() < Integer.BYTES) {
                        System.err.println("[" + Reference.NAME + "] ToClientReceiveLapisCountPacket: not enough data for Y position");
                        return new ToClientReceiveLapisCountPacket(0, 0, 0, 0);
                }
                int enchantingTableYPosition = buf.readInt();

                if (buf.readableBytes() < Integer.BYTES) {
                        System.err.println("[" + Reference.NAME + "] ToClientReceiveLapisCountPacket: not enough data for Z position");
                        return new ToClientReceiveLapisCountPacket(0, 0, 0, 0);
                }
                int enchantingTableZPosition = buf.readInt();

                return new ToClientReceiveLapisCountPacket(lapisCountIn, enchantingTableXPosition, enchantingTableYPosition, enchantingTableZPosition);
        }

	public void encode(FriendlyByteBuf buf) {
		buf.writeInt(lapisCount);
		buf.writeInt(enchantingTableXPosition);
		buf.writeInt(enchantingTableYPosition);
		buf.writeInt(enchantingTableZPosition);
	}

	public static void handle(PacketContext<ToClientReceiveLapisCountPacket> ctx) {
		if (ctx.side().equals(Side.CLIENT)) {
			ToClientReceiveLapisCountPacket packet = ctx.message();
			ClientUtil.syncLapisToClients(packet.lapisCount, new BlockPos(packet.enchantingTableXPosition, packet.enchantingTableYPosition, packet.enchantingTableZPosition));
		}
	}
}