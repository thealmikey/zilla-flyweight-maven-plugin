// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class EnumWithUint32FW extends Flyweight {
  private static final int FIELD_OFFSET_VALUE = 0;

  private static final int FIELD_SIZE_VALUE = BitUtil.SIZE_OF_INT;

  @Override
  public int limit() {
    return offset() + FIELD_SIZE_VALUE;
  }

  public EnumWithUint32 get() {
    return EnumWithUint32.valueOf(buffer().getInt(offset() + FIELD_OFFSET_VALUE) & 0xFFFF_FFFFL);
  }

  @Override
  public EnumWithUint32FW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null || limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public EnumWithUint32FW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    return maxLimit() == offset() ? "null" : get().toString();
  }

  public static final class Builder extends Flyweight.Builder<EnumWithUint32FW> {
    private boolean valueSet;

    public Builder() {
      super(new EnumWithUint32FW());
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    public Builder set(EnumWithUint32FW value) {
      int newLimit = offset() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(offset(), value.buffer(), value.offset(), value.sizeof());
      limit(newLimit);
      valueSet = true;
      return this;
    }

    public Builder set(EnumWithUint32 value) {
      MutableDirectBuffer buffer = buffer();
      int offset = offset();
      int newLimit = offset + FIELD_SIZE_VALUE;
      checkLimit(newLimit, maxLimit());
      buffer.putInt(offset, (int) (value.value() & 0xFFFF_FFFFL));
      limit(newLimit);
      valueSet = true;
      return this;
    }

    @Override
    public EnumWithUint32FW build() {
      if (!valueSet) {
        throw new IllegalStateException("EnumWithUint32 not set");
      }
      return super.build();
    }
  }
}
