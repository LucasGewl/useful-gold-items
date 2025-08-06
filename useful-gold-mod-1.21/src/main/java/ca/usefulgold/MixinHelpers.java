package ca.usefulgold;

import net.minecraft.server.network.ServerPlayerEntity;

import java.util.List;
import java.util.Objects;

public class MixinHelpers {
    public static ServerPlayerEntity get_server_player(String player_string, List<ServerPlayerEntity> players){
        for (ServerPlayerEntity player: players){
            if (Objects.equals(player.toString(), player_string)){
                return player;
            }
        }
        return null;
    }
}
