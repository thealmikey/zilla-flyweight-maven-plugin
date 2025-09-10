// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class NestedAllDefaultingFW extends Flyweight {
  public static final int FIELD_OFFSET_FIXED1 = 0;

  private static final int FIELD_SIZE_FIXED1 = 1;

  public static final int FIELD_OFFSET_INTEGERS = FIELD_OFFSET_FIXED1 + FIELD_SIZE_FIXED1;

  private final IntegersFW integersRO = new IntegersFW();

  public int fixed1() {
    return (int)(buffer().getByte(offset() + FIELD_OFFSET_FIXED1) & 0xFF);
  }

  public IntegersFW integers() {
    return integersRO;
  }

  @Override
  public NestedAllDefaultingFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    integersRO.wrap(buffer, offset + FIELD_OFFSET_INTEGERS, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public NestedAllDefaultingFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == integersRO.tryWrap(buffer, offset + FIELD_OFFSET_INTEGERS, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return integersRO.limit();
  }

  @Override
  public String toString() {
    return String.format("NESTED_ALL_DEFAULTING [fixed1=%d, integers=%s]", fixed1(), integers());
  }

  public static final class Builder extends Flyweight.Builder<NestedAllDefaultingFW> {
    private static final int INDEX_FIXED1 = 0;

    public static final int DEFAULT_FIXED1 = 11;

    private static final int INDEX_INTEGERS = 1;

    private static final int FIELD_COUNT = 2;

    private final IntegersFW.Builder integersRW = new IntegersFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new NestedAllDefaultingFW());
    }

    public Builder fixed1(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed1\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"fixed1\"", value));
      }
      assert lastFieldSet == INDEX_FIXED1 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED1;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      lastFieldSet = INDEX_FIXED1;
      limit(newLimit);
      return this;
    }

    public Builder integers(Consumer<IntegersFW.Builder> mutator) {
      if (lastFieldSet < INDEX_FIXED1) {
        fixed1(DEFAULT_FIXED1);
      }
      assert lastFieldSet == INDEX_INTEGERS - 1;
      IntegersFW.Builder integersRW = this.integersRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(integersRW);
      limit(integersRW.build().limit());
      lastFieldSet = INDEX_INTEGERS;
      return this;
    }

    public Builder integers(IntegersFW field) {
      if (lastFieldSet < INDEX_FIXED1) {
        fixed1(DEFAULT_FIXED1);
      }
      assert lastFieldSet == INDEX_INTEGERS - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_INTEGERS;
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
    public Builder set(NestedAllDefaultingFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public NestedAllDefaultingFW build() {
      if (lastFieldSet < INDEX_INTEGERS) {
        integers(b -> { });
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
