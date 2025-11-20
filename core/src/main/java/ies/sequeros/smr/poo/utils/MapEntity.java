package ies.sequeros.smr.poo.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
import com.badlogic.gdx.utils.ObjectMap;

import java.util.ArrayList;
import java.util.List;

public class MapEntity {
    private static MapEntity instance; // 🧱 Singleton instance

    private TiledMap map;
    private final ObjectMap<String, TextureRegion> entityRegions = new ObjectMap<>();

    // 🔒 Constructor privado: evita instanciación directa
    private MapEntity() {
    }

    // 🔑 Método de acceso global (Singleton)
    public static MapEntity getInstance() {
        if (instance == null) {
            instance = new MapEntity();
        }
        return instance;
    }

    /**
     * Carga un mapa TMX y crea un índice de entidades a partir de la capa indicada.
     *
     * @param tmxPath   Ruta al archivo .tmx (ej: "maps/level1.tmx")
     * @param layerName Nombre de la capa de objetos que contiene las entidades
     */
    public void load(String tmxPath, String layerName) {
        this.map = new TmxMapLoader().load(tmxPath);
        entityRegions.clear();
        loadEntities(layerName);
    }
    public void load(TiledMap  map, String layerName) {
        this.map = map; //new TmxMapLoader().load(tmxPath);
        entityRegions.clear();
        loadEntities(layerName);
    }
    /**
     * Carga las entidades desde una capa del mapa TMX.
     */
    private void loadEntities(String layerName) {
        MapLayer layer = map.getLayers().get(layerName);
        if (layer == null) {
            Gdx.app.error("MapEntityLoader", "No existe la capa: " + layerName);
            return;
        }

        for (MapObject obj : layer.getObjects()) {

            if (!(obj instanceof TiledMapTileMapObject )) continue;
            TiledMapTileMapObject tileObj = (TiledMapTileMapObject) obj;

            String name = obj.getName();
            if (name == null || name.isEmpty()) continue;

            TextureRegion region = tileObj.getTile().getTextureRegion();
            if (region != null) {
                entityRegions.put(name, region);
                Gdx.app.log("MapEntityLoader", "Entidad cargada: " + name);
            }
        }
    }

    /**
     * Devuelve la textura de la entidad por nombre (o null si no existe)
     */
    public TextureRegion getRegion(String name) {
        return entityRegions.get(name);
    }

    /**
     * Permite registrar manualmente una entidad (por código)
     */
    public void addEntity(String name, TextureRegion region) {
        if (name == null || region == null) return;
        entityRegions.put(name, region);
    }

    /**
     * Devuelve el mapa completo (útil para debug o inspección)
     */
    public ObjectMap<String, TextureRegion> getAllEntities() {
        return entityRegions;
    }
    public List<String> getNames(){
        List<String> keyList = new ArrayList<>();
        for (String key : entityRegions.keys()) {
            keyList.add(key);
        }
        return   keyList;
    }
    public TiledMap getMap() {
        return map;
    }

    /**
     * Libera los recursos del mapa
     */
    public void dispose() {
        if (map != null) map.dispose();
        entityRegions.clear();
        instance = null;
    }
}
