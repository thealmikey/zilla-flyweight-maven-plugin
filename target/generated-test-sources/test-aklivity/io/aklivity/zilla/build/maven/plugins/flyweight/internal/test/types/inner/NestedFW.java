// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class NestedFW extends Flyweight {
  public static final int FIELD_OFFSET_FIXED4 = 0;

  private static final int FIELD_SIZE_FIXED4 = 8;

  public static final int FIELD_OFFSET_FLAT = FIELD_OFFSET_FIXED4 + FIELD_SIZE_FIXED4;

  public static final int FIELD_OFFSET_FIXED5 = 0;

  private static final int FIELD_SIZE_FIXED5 = 8;

  private final FlatFW flatRO = new FlatFW();

  public long fixed4() {
    return buffer().getLong(offset() + FIELD_OFFSET_FIXED4);
  }

  public FlatFW flat() {
    return flatRO;
  }

  public long fixed5() {
    return buffer().getLong(flatRO.limit() + FIELD_OFFSET_FIXED5);
  }

  @Override
  public NestedFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    flatRO.wrap(buffer, offset + FIELD_OFFSET_FLAT, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public NestedFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == flatRO.tryWrap(buffer, offset + FIELD_OFFSET_FLAT, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return flatRO.limit() + FIELD_OFFSET_FIXED5 + FIELD_SIZE_FIXED5;
  }

  @Override
  public String toString() {
    return String.format("NESTED [fixed4=%d, flat=%s, fixed5=%d]", fixed4(), flat(), fixed5());
  }

  public static final class Builder extends Flyweight.Builder<NestedFW> {
    private static final int INDEX_FIXED4 = 0;

    public static final long DEFAULT_FIXED4 = 444;

    private static final int INDEX_FLAT = 1;

    private static final int INDEX_FIXED5 = 2;

    private static final int FIELD_COUNT = 3;

    private final FlatFW.Builder flatRW = new FlatFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new NestedFW());
    }

    public Builder fixed4(long value) {
      if (value < 0L) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed4\"", value));
      }
      assert lastFieldSet == INDEX_FIXED4 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED4;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_FIXED4;
      limit(newLimit);
      return this;
    }

    public Builder flat(Consumer<FlatFW.Builder> mutator) {
      if (lastFieldSet < INDEX_FIXED4) {
        fixed4(DEFAULT_FIXED4);
      }
      assert lastFieldSet == INDEX_FLAT - 1;
      FlatFW.Builder flatRW = this.flatRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(flatRW);
      limit(flatRW.build().limit());
      lastFieldSet = INDEX_FLAT;
      return this;
    }

    public Builder flat(FlatFW field) {
      if (lastFieldSet < INDEX_FIXED4) {
        fixed4(DEFAULT_FIXED4);
      }
      assert lastFieldSet == INDEX_FLAT - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_FLAT;
      return this;
    }

    public Builder fixed5(long value) {
      if (lastFieldSet < INDEX_FLAT) {
        flat(b -> { });
      }
      assert lastFieldSet == INDEX_FIXED5 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED5;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_FIXED5;
      limit(newLimit);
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
    public Builder set(NestedFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public NestedFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
