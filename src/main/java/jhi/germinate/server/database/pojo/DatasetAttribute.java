package jhi.germinate.server.database.pojo;

import lombok.*;
import lombok.experimental.Accessors;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Accessors(chain = true)
public class DatasetAttribute
{
	private Integer attributeId;
	private String  attributeName;
	private String  attributeValue;
}
