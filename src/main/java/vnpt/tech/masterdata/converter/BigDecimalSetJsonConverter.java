package vnpt.tech.masterdata.converter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Set;

@Converter
public class BigDecimalSetJsonConverter implements AttributeConverter<Set<BigDecimal>, String> {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(Set<BigDecimal> attribute) {
        try {
            return attribute == null ? null : objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new RuntimeException("Could not convert Set<BigDecimal> to JSON", e);
        }
    }

    @Override
    public Set<BigDecimal> convertToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty())
                    ? Collections.emptySet()
                    : objectMapper.readValue(dbData, new TypeReference<Set<BigDecimal>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Could not convert JSON to Set<BigDecimal>", e);
        }
    }
}
