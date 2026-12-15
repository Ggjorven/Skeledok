package skeledok.dtos;

import java.util.List;

public record CreatePlantRequest (String name,
                                  String blockTypeCode,
                                  Double height,
                                  List<VertexRequest> vertices){

}