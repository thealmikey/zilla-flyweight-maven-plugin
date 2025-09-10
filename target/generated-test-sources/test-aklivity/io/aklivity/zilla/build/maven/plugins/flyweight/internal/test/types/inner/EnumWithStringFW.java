// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.Charset;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class EnumWithStringFW extends Flyweight {
  private final String8FW stringRO = new String8FW();

  public String8FW string() {
    return stringRO;
  }

  @Override
  public int limit() {
    return stringRO.limit();
  }

  public EnumWithString get() {
    return stringRO.asString() != null ? EnumWithString.valueOf(stringRO.asString().toUpperCase()) : null;
  }

  @Override
  public EnumWithStringFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
  public EnumWithStringFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    stringRO.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    return maxLimit() == offset() ? "null" : get().toString();
  }

  public static final class Builder extends Flyweight.Builder<EnumWithStringFW> {
    private boolean valueSet;

    private final String8FW.Builder stringRW = new String8FW.Builder();

    public Builder() {
      super(new EnumWithStringFW());
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      stringRW.wrap(buffer, offset, maxLimit);
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    public Builder set(EnumWithStringFW value) {
      stringRW.set(value.string());
      limit(stringRW.build().limit());
      valueSet = true;
      return this;
    }

    public Builder set(EnumWithString value, Charset charset) {
      stringRW.set(value.value(), charset);
      limit(stringRW.build().limit());
      valueSet = true;
      return this;
    }

    @Override
    public EnumWithStringFW build() {
      if (!valueSet) {
        throw new IllegalStateException("EnumWithString not set");
      }
      return super.build();
    }
  }
}
