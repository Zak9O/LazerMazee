package Model.Pieces.Types;

import Model.Pieces.CellBlocker;
import Model.Pieces.LaserPiece;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
  @JsonSubTypes.Type(value = CellBlocker.class, name = "CellBlocker"),
  @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece")
})
public interface NotATokenPiece {}
