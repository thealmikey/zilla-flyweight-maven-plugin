// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String16FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String32FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class StructWithMultipleString32DefaultsFW extends Flyweight {
  public static final int FIELD_OFFSET_FIELD1 = 0;

  public static final int FIELD_OFFSET_FIELD2 = 0;

  public static final int FIELD_OFFSET_FIELD3 = 0;

  private String32FW field1RO = new String32FW();

  private String32FW field2RO = new String32FW();

  private String16FW field3RO = new String16FW();

  public String32FW field1() {
    return field1RO;
  }

  public String32FW field2() {
    return field2RO;
  }

  public String16FW field3() {
    return field3RO;
  }

  @Override
  public StructWithMultipleString32DefaultsFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    field1RO.wrap(buffer, offset + FIELD_OFFSET_FIELD1, maxLimit);
    field2RO.wrap(buffer, field1RO.limit() + FIELD_OFFSET_FIELD2, maxLimit);
    field3RO.wrap(buffer, field2RO.limit() + FIELD_OFFSET_FIELD3, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public StructWithMultipleString32DefaultsFW tryWrap(DirectBuffer buffer, int offset,
      int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == field1RO.tryWrap(buffer, offset + FIELD_OFFSET_FIELD1, maxLimit)) {
      return null;
    }
    if (null == field2RO.tryWrap(buffer, field1RO.limit() + FIELD_OFFSET_FIELD2, maxLimit)) {
      return null;
    }
    if (null == field3RO.tryWrap(buffer, field2RO.limit() + FIELD_OFFSET_FIELD3, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return field3RO.limit();
  }

  @Override
  public String toString() {
    return String.format("STRUCT_WITH_MULTIPLE_STRING32_DEFAULTS [field1=%s, field2=%s, field3=%s]", field1RO.asString(), field2RO.asString(), field3RO.asString());
  }

  public static final class Builder extends Flyweight.Builder<StructWithMultipleString32DefaultsFW> {
    private static final int INDEX_FIELD1 = 0;

    public static final String DEFAULT_FIELD1 = "field1";

    private static final int INDEX_FIELD2 = 1;

    public static final String DEFAULT_FIELD2 = "field2";

    private static final int INDEX_FIELD3 = 2;

    public static final String DEFAULT_FIELD3 = null;

    private static final int FIELD_COUNT = 3;

    private final String32FW.Builder field1RW = new String32FW.Builder();

    private final String32FW.Builder field2RW = new String32FW.Builder();

    private final String16FW.Builder field3RW = new String16FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new StructWithMultipleString32DefaultsFW());
    }

    private String32FW.Builder field1() {
      assert lastFieldSet == INDEX_FIELD1 - 1;
      return field1RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder field1(String value) {
      String32FW.Builder field1RW = field1();
      field1RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_FIELD1;
      limit(field1RW.build().limit());
      return this;
    }

    public Builder field1(String32FW value) {
      String32FW.Builder field1RW = field1();
      field1RW.set(value);
      lastFieldSet = INDEX_FIELD1;
      limit(field1RW.build().limit());
      return this;
    }

    public Builder field1(DirectBuffer buffer, int offset, int length) {
      String32FW.Builder field1RW = field1();
      field1RW.set(buffer, offset, length);
      lastFieldSet = INDEX_FIELD1;
      limit(field1RW.build().limit());
      return this;
    }

    public Builder field1(Consumer<String32FW.Builder> mutator) {
      String32FW.Builder field1RW = field1();
      mutator.accept(field1RW);
      limit(field1RW.build().limit());
      lastFieldSet = INDEX_FIELD1;
      return this;
    }

    private String32FW.Builder field2() {
      if (lastFieldSet < INDEX_FIELD1) {
        field1("field1");
      }
      assert lastFieldSet == INDEX_FIELD2 - 1;
      return field2RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder field2(String value) {
      String32FW.Builder field2RW = field2();
      field2RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_FIELD2;
      limit(field2RW.build().limit());
      return this;
    }

    public Builder field2(String32FW value) {
      String32FW.Builder field2RW = field2();
      field2RW.set(value);
      lastFieldSet = INDEX_FIELD2;
      limit(field2RW.build().limit());
      return this;
    }

    public Builder field2(DirectBuffer buffer, int offset, int length) {
      String32FW.Builder field2RW = field2();
      field2RW.set(buffer, offset, length);
      lastFieldSet = INDEX_FIELD2;
      limit(field2RW.build().limit());
      return this;
    }

    public Builder field2(Consumer<String32FW.Builder> mutator) {
      String32FW.Builder field2RW = field2();
      mutator.accept(field2RW);
      limit(field2RW.build().limit());
      lastFieldSet = INDEX_FIELD2;
      return this;
    }

    private String16FW.Builder field3() {
      if (lastFieldSet < INDEX_FIELD2) {
        field2("field2");
      }
      assert lastFieldSet == INDEX_FIELD3 - 1;
      return field3RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder field3(String value) {
      String16FW.Builder field3RW = field3();
      field3RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_FIELD3;
      limit(field3RW.build().limit());
      return this;
    }

    public Builder field3(String16FW value) {
      String16FW.Builder field3RW = field3();
      field3RW.set(value);
      lastFieldSet = INDEX_FIELD3;
      limit(field3RW.build().limit());
      return this;
    }

    public Builder field3(DirectBuffer buffer, int offset, int length) {
      String16FW.Builder field3RW = field3();
      field3RW.set(buffer, offset, length);
      lastFieldSet = INDEX_FIELD3;
      limit(field3RW.build().limit());
      return this;
    }

    public Builder field3(Consumer<String16FW.Builder> mutator) {
      String16FW.Builder field3RW = field3();
      mutator.accept(field3RW);
      limit(field3RW.build().limit());
      lastFieldSet = INDEX_FIELD3;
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
    public Builder set(StructWithMultipleString32DefaultsFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public StructWithMultipleString32DefaultsFW build() {
      if (lastFieldSet < INDEX_FIELD3) {
        field3((String) null);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
