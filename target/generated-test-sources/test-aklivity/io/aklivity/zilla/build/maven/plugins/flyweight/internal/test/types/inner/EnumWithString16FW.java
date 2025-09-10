// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String16FW;
import java.nio.charset.Charset;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class EnumWithString16FW extends Flyweight {
  private final String16FW stringRO = new String16FW();

  public String16FW string() {
    return stringRO;
  }

  @Override
  public int limit() {
    return stringRO.limit();
  }

  public EnumWithString16 get() {
    return stringRO.asString() != null ? EnumWithString16.valueOf(stringRO.asString().toUpperCase()) : null;
  }

  @Override
  public EnumWithString16FW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    if (stringRO.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public EnumWithString16FW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    stringRO.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    return maxLimit() == offset() ? "null" : get().toString();
  }

  public static final class Builder extends Flyweight.Builder<EnumWithString16FW> {
    private boolean valueSet;

    private final String16FW.Builder stringRW = new String16FW.Builder();

    public Builder() {
      super(new EnumWithString16FW());
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      stringRW.wrap(buffer, offset, maxLimit);
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    public Builder set(EnumWithString16FW value) {
      stringRW.set(value.string());
      limit(stringRW.build().limit());
      valueSet = true;
      return this;
    }

    public Builder set(EnumWithString16 value, Charset charset) {
      stringRW.set(value.value(), charset);
      limit(stringRW.build().limit());
      valueSet = true;
      return this;
    }

    @Override
    public EnumWithString16FW build() {
      if (!valueSet) {
        throw new IllegalStateException("EnumWithString16 not set");
      }
      return super.build();
    }
  }
}
