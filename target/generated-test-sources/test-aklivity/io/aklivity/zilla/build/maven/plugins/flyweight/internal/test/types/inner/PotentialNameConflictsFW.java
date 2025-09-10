// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.OctetsFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PotentialNameConflictsFW extends Flyweight {
  public static final int FIELD_OFFSET_VALUE = 0;

  public static final int FIELD_OFFSET_NEW_LIMIT = 0;

  private static final int FIELD_SIZE_NEW_LIMIT = 4;

  public static final int FIELD_OFFSET_BUFFER = FIELD_OFFSET_NEW_LIMIT + FIELD_SIZE_NEW_LIMIT;

  public static final int FIELD_OFFSET_OFFSET = 0;

  public static final int FIELD_OFFSET_LIMIT = 0;

  private final String8FW valueRO = new String8FW();

  private final String8FW bufferRO = new String8FW();

  private final OctetsFW offsetRO = new OctetsFW();

  private final String8FW limitRO = new String8FW();

  public String8FW value() {
    return valueRO;
  }

  public int newLimit() {
    return buffer().getInt(valueRO.limit() + FIELD_OFFSET_NEW_LIMIT);
  }

  public String8FW buffer$() {
    return bufferRO;
  }

  public OctetsFW offset$() {
    return offsetRO;
  }

  public String8FW limit$() {
    return limitRO;
  }

  @Override
  public PotentialNameConflictsFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    valueRO.wrap(buffer, offset + FIELD_OFFSET_VALUE, maxLimit);
    bufferRO.wrap(buffer, valueRO.limit() + FIELD_OFFSET_BUFFER, maxLimit);
    offsetRO.wrap(buffer, bufferRO.limit() + FIELD_OFFSET_OFFSET, bufferRO.limit() + FIELD_OFFSET_OFFSET + 10);
    limitRO.wrap(buffer, offsetRO.limit() + FIELD_OFFSET_LIMIT, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PotentialNameConflictsFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == valueRO.tryWrap(buffer, offset + FIELD_OFFSET_VALUE, maxLimit)) {
      return null;
    }
    if (null == bufferRO.tryWrap(buffer, valueRO.limit() + FIELD_OFFSET_BUFFER, maxLimit)) {
      return null;
    }
    int limit;
    limit = bufferRO.limit() + FIELD_OFFSET_OFFSET + 10;
    if (limit > maxLimit || null == offsetRO.tryWrap(buffer, bufferRO.limit() + FIELD_OFFSET_OFFSET, limit)) {
      return null;
    }
    if (null == limitRO.tryWrap(buffer, offsetRO.limit() + FIELD_OFFSET_LIMIT, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return limitRO.limit();
  }

  @Override
  public String toString() {
    return String.format("POTENTIAL_NAME_CONFLICTS [value=%s, newLimit=%d, buffer=%s, offset=%s, limit=%s]", valueRO.asString(), newLimit(), bufferRO.asString(), offset(), limitRO.asString());
  }

  public static final class Builder extends Flyweight.Builder<PotentialNameConflictsFW> {
    private static final int INDEX_VALUE = 0;

    private static final int INDEX_NEW_LIMIT = 1;

    private static final int INDEX_BUFFER = 2;

    private static final int INDEX_OFFSET = 3;

    private static final int INDEX_LIMIT = 4;

    private static final int FIELD_COUNT = 5;

    private final String8FW.Builder valueRW = new String8FW.Builder();

    private final String8FW.Builder bufferRW = new String8FW.Builder();

    private final OctetsFW.Builder offsetRW = new OctetsFW.Builder();

    private final String8FW.Builder limitRW = new String8FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new PotentialNameConflictsFW());
    }

    private String8FW.Builder value() {
      assert lastFieldSet == INDEX_VALUE - 1;
      return valueRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder value(String value) {
      String8FW.Builder valueRW = value();
      valueRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_VALUE;
      limit(valueRW.build().limit());
      return this;
    }

    public Builder value(String8FW value) {
      String8FW.Builder valueRW = value();
      valueRW.set(value);
      lastFieldSet = INDEX_VALUE;
      limit(valueRW.build().limit());
      return this;
    }

    public Builder value(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder valueRW = value();
      valueRW.set(buffer, offset, length);
      lastFieldSet = INDEX_VALUE;
      limit(valueRW.build().limit());
      return this;
    }

    public Builder value(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder valueRW = value();
      mutator.accept(valueRW);
      limit(valueRW.build().limit());
      lastFieldSet = INDEX_VALUE;
      return this;
    }

    public Builder newLimit(int value) {
      assert lastFieldSet == INDEX_NEW_LIMIT - 1;
      int newLimit = limit() + FIELD_SIZE_NEW_LIMIT;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_NEW_LIMIT;
      limit(newLimit);
      return this;
    }

    private String8FW.Builder buffer$() {
      assert lastFieldSet == INDEX_BUFFER - 1;
      return bufferRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder buffer$(String value) {
      String8FW.Builder bufferRW = buffer$();
      bufferRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_BUFFER;
      limit(bufferRW.build().limit());
      return this;
    }

    public Builder buffer$(String8FW value) {
      String8FW.Builder bufferRW = buffer$();
      bufferRW.set(value);
      lastFieldSet = INDEX_BUFFER;
      limit(bufferRW.build().limit());
      return this;
    }

    public Builder buffer$(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder bufferRW = buffer$();
      bufferRW.set(buffer, offset, length);
      lastFieldSet = INDEX_BUFFER;
      limit(bufferRW.build().limit());
      return this;
    }

    public Builder buffer$(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder bufferRW = buffer$();
      mutator.accept(bufferRW);
      limit(bufferRW.build().limit());
      lastFieldSet = INDEX_BUFFER;
      return this;
    }

    private OctetsFW.Builder offset$() {
      assert lastFieldSet == INDEX_OFFSET - 1;
      int newLimit = limit() + 10;
      checkLimit(newLimit, maxLimit());
      return offsetRW.wrap(buffer(), limit(), newLimit);
    }

    public Builder offset$(OctetsFW value) {
      OctetsFW.Builder offsetRW = offset$();
      offsetRW.set(value);
      int expectedLimit = offsetRW.maxLimit();
      int actualLimit = offsetRW.build().limit();
      if (actualLimit != expectedLimit) {
        throw new IllegalStateException(String.format("%d instead of %d bytes have been set for field \"offset\"", actualLimit - limit(), expectedLimit - limit()));
      }
      limit(offsetRW.maxLimit());
      lastFieldSet = INDEX_OFFSET;
      return this;
    }

    public Builder offset$(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder offsetRW = offset$();
      mutator.accept(offsetRW);
      int expectedLimit = offsetRW.maxLimit();
      int actualLimit = offsetRW.build().limit();
      if (actualLimit != expectedLimit) {
        throw new IllegalStateException(String.format("%d instead of %d bytes have been set for field \"offset\"", actualLimit - limit(), expectedLimit - limit()));
      }
      limit(offsetRW.maxLimit());
      lastFieldSet = INDEX_OFFSET;
      return this;
    }

    public Builder offset$(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder offsetRW = offset$();
      int fieldSize = offsetRW.maxLimit() - limit();
      if (length != fieldSize) {
        throw new IllegalArgumentException(String.format("Invalid length %d for field \"offset\", expected %d", length, fieldSize));
      }
      offsetRW.set(buffer, offset, length);
      limit(offsetRW.build().limit());
      lastFieldSet = INDEX_OFFSET;
      return this;
    }

    private String8FW.Builder limit$() {
      assert lastFieldSet == INDEX_LIMIT - 1;
      return limitRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder limit$(String value) {
      String8FW.Builder limitRW = limit$();
      limitRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_LIMIT;
      limit(limitRW.build().limit());
      return this;
    }

    public Builder limit$(String8FW value) {
      String8FW.Builder limitRW = limit$();
      limitRW.set(value);
      lastFieldSet = INDEX_LIMIT;
      limit(limitRW.build().limit());
      return this;
    }

    public Builder limit$(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder limitRW = limit$();
      limitRW.set(buffer, offset, length);
      lastFieldSet = INDEX_LIMIT;
      limit(limitRW.build().limit());
      return this;
    }

    public Builder limit$(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder limitRW = limit$();
      mutator.accept(limitRW);
      limit(limitRW.build().limit());
      lastFieldSet = INDEX_LIMIT;
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(PotentialNameConflictsFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PotentialNameConflictsFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
