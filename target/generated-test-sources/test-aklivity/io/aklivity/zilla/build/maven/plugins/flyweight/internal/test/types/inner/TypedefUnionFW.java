// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.OctetsFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.StringFW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class TypedefUnionFW extends Flyweight {
  private static final int FIELD_SIZE_KIND = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_OFFSET_KIND = 0;

  public static final int KIND_OCTETS4 = 1;

  public static final int FIELD_OFFSET_OCTETS4 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_OCTETS4 = 4;

  public static final int KIND_OCTETS16 = 2;

  public static final int FIELD_OFFSET_OCTETS16 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_OCTETS16 = 16;

  public static final int KIND_STRING1 = 3;

  public static final int FIELD_OFFSET_STRING1 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private OctetsFW octets4RO;

  private OctetsFW octets16RO;

  private String8FW string1RO;

  public int kind() {
    return buffer().getByte(offset() + FIELD_OFFSET_KIND) & 0xFF;
  }

  public OctetsFW octets4() {
    if (octets4RO == null) {
      octets4RO = new OctetsFW();
    }
    return octets4RO;
  }

  public OctetsFW octets16() {
    if (octets16RO == null) {
      octets16RO = new OctetsFW();
    }
    return octets16RO;
  }

  public String8FW string1() {
    if (string1RO == null) {
      string1RO = new String8FW();
    }
    return string1RO;
  }

  @Override
  public TypedefUnionFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    switch (kind()) {
      case KIND_OCTETS4: {
        if (octets4().tryWrap(buffer, offset + FIELD_OFFSET_OCTETS4, offset + FIELD_OFFSET_OCTETS4 + 4) == null) {
          return null;
        }
        break;
      }
      case KIND_OCTETS16: {
        if (octets16().tryWrap(buffer, offset + FIELD_OFFSET_OCTETS16, offset + FIELD_OFFSET_OCTETS16 + 16) == null) {
          return null;
        }
        break;
      }
      case KIND_STRING1: {
        if (string1().tryWrap(buffer, offset + FIELD_OFFSET_STRING1, maxLimit) == null) {
          return null;
        }
        break;
      }
      default: {
        break;
      }
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public TypedefUnionFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case KIND_OCTETS4: {
        octets4().wrap(buffer, offset + FIELD_OFFSET_OCTETS4, offset + FIELD_OFFSET_OCTETS4 + 4);
        break;
      }
      case KIND_OCTETS16: {
        octets16().wrap(buffer, offset + FIELD_OFFSET_OCTETS16, offset + FIELD_OFFSET_OCTETS16 + 16);
        break;
      }
      case KIND_STRING1: {
        string1().wrap(buffer, offset + FIELD_OFFSET_STRING1, maxLimit);
        break;
      }
      default: {
        break;
      }
    }
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public int limit() {
    switch (kind()) {
      case KIND_OCTETS4: {
        return octets4().limit();
      }
      case KIND_OCTETS16: {
        return octets16().limit();
      }
      case KIND_STRING1: {
        return string1().limit();
      }
      default: {
        return offset();
      }
    }
  }

  @Override
  public String toString() {
    switch (kind()) {
      case KIND_OCTETS4: {
        return String.format("TYPEDEF_UNION [octets4=%s]", octets4());
      }
      case KIND_OCTETS16: {
        return String.format("TYPEDEF_UNION [octets16=%s]", octets16());
      }
      case KIND_STRING1: {
        return String.format("TYPEDEF_UNION [string1=%s]", string1());
      }
      default: {
        return String.format("TYPEDEF_UNION [unknown]");
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<TypedefUnionFW> {
    private OctetsFW.Builder octets4RW;

    private OctetsFW.Builder octets16RW;

    private String8FW.Builder string1RW;

    public Builder() {
      super(new TypedefUnionFW());
    }

    public Builder kind(int value) {
      buffer().putByte(offset() + FIELD_OFFSET_KIND, (byte)(value & 0xFF));
      return this;
    }

    private OctetsFW.Builder octets4() {
      int newLimit = offset() + FIELD_OFFSET_OCTETS4 + FIELD_SIZE_OCTETS4;
      checkLimit(newLimit, maxLimit());
      if (octets4RW == null) {
        octets4RW = new OctetsFW.Builder();
      }
      return octets4RW.wrap(buffer(), offset() + FIELD_OFFSET_OCTETS4, newLimit);
    }

    public Builder octets4(Consumer<OctetsFW.Builder> mutator) {
      kind(KIND_OCTETS4);
      OctetsFW.Builder octets4 = octets4();
      mutator.accept(octets4);
      limit(octets4.build().limit());
      return this;
    }

    public Builder octets4(OctetsFW field) {
      kind(KIND_OCTETS4);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private OctetsFW.Builder octets16() {
      int newLimit = offset() + FIELD_OFFSET_OCTETS16 + FIELD_SIZE_OCTETS16;
      checkLimit(newLimit, maxLimit());
      if (octets16RW == null) {
        octets16RW = new OctetsFW.Builder();
      }
      return octets16RW.wrap(buffer(), offset() + FIELD_OFFSET_OCTETS16, newLimit);
    }

    public Builder octets16(Consumer<OctetsFW.Builder> mutator) {
      kind(KIND_OCTETS16);
      OctetsFW.Builder octets16 = octets16();
      mutator.accept(octets16);
      limit(octets16.build().limit());
      return this;
    }

    public Builder octets16(OctetsFW field) {
      kind(KIND_OCTETS16);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private String8FW.Builder string1() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (string1RW == null) {
        string1RW = new String8FW.Builder();
      }
      return string1RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING1, newLimit);
    }

    public Builder string1(String value) {
      kind(KIND_STRING1);
      String8FW.Builder string1 = string1();
      string1.set(value, StandardCharsets.UTF_8);
      limit(string1.build().limit());
      return this;
    }

    public Builder string1(StringFW value) {
      kind(KIND_STRING1);
      String8FW.Builder string1 = string1();
      string1.set(value);
      limit(string1.build().limit());
      return this;
    }

    public Builder string1(Consumer<String8FW.Builder> mutator) {
      kind(KIND_STRING1);
      String8FW.Builder string1RW = string1();
      mutator.accept(string1RW);
      limit(string1RW.build().limit());
      return this;
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }
  }
}
