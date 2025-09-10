// Generated from io/aklivity/zilla/build/maven/plugins/flyweight/internal/parser/Flyweight.g4 by ANTLR 4.13.0
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.parser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link FlyweightParser}.
 */
public interface FlyweightListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#specification}.
	 * @param ctx the parse tree
	 */
	void enterSpecification(FlyweightParser.SpecificationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#specification}.
	 * @param ctx the parse tree
	 */
	void exitSpecification(FlyweightParser.SpecificationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#scope}.
	 * @param ctx the parse tree
	 */
	void enterScope(FlyweightParser.ScopeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#scope}.
	 * @param ctx the parse tree
	 */
	void exitScope(FlyweightParser.ScopeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#option}.
	 * @param ctx the parse tree
	 */
	void enterOption(FlyweightParser.OptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#option}.
	 * @param ctx the parse tree
	 */
	void exitOption(FlyweightParser.OptionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#optionByteOrder}.
	 * @param ctx the parse tree
	 */
	void enterOptionByteOrder(FlyweightParser.OptionByteOrderContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#optionByteOrder}.
	 * @param ctx the parse tree
	 */
	void exitOptionByteOrder(FlyweightParser.OptionByteOrderContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#scoped_name}.
	 * @param ctx the parse tree
	 */
	void enterScoped_name(FlyweightParser.Scoped_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#scoped_name}.
	 * @param ctx the parse tree
	 */
	void exitScoped_name(FlyweightParser.Scoped_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(FlyweightParser.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(FlyweightParser.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#positive_int_const}.
	 * @param ctx the parse tree
	 */
	void enterPositive_int_const(FlyweightParser.Positive_int_constContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#positive_int_const}.
	 * @param ctx the parse tree
	 */
	void exitPositive_int_const(FlyweightParser.Positive_int_constContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#type_decl}.
	 * @param ctx the parse tree
	 */
	void enterType_decl(FlyweightParser.Type_declContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#type_decl}.
	 * @param ctx the parse tree
	 */
	void exitType_decl(FlyweightParser.Type_declContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#type_declarator}.
	 * @param ctx the parse tree
	 */
	void enterType_declarator(FlyweightParser.Type_declaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#type_declarator}.
	 * @param ctx the parse tree
	 */
	void exitType_declarator(FlyweightParser.Type_declaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#type_spec}.
	 * @param ctx the parse tree
	 */
	void enterType_spec(FlyweightParser.Type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#type_spec}.
	 * @param ctx the parse tree
	 */
	void exitType_spec(FlyweightParser.Type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#simple_type_spec}.
	 * @param ctx the parse tree
	 */
	void enterSimple_type_spec(FlyweightParser.Simple_type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#simple_type_spec}.
	 * @param ctx the parse tree
	 */
	void exitSimple_type_spec(FlyweightParser.Simple_type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#base_type_spec}.
	 * @param ctx the parse tree
	 */
	void enterBase_type_spec(FlyweightParser.Base_type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#base_type_spec}.
	 * @param ctx the parse tree
	 */
	void exitBase_type_spec(FlyweightParser.Base_type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#constr_type_spec}.
	 * @param ctx the parse tree
	 */
	void enterConstr_type_spec(FlyweightParser.Constr_type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#constr_type_spec}.
	 * @param ctx the parse tree
	 */
	void exitConstr_type_spec(FlyweightParser.Constr_type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#declarators}.
	 * @param ctx the parse tree
	 */
	void enterDeclarators(FlyweightParser.DeclaratorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#declarators}.
	 * @param ctx the parse tree
	 */
	void exitDeclarators(FlyweightParser.DeclaratorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#declarator}.
	 * @param ctx the parse tree
	 */
	void enterDeclarator(FlyweightParser.DeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#declarator}.
	 * @param ctx the parse tree
	 */
	void exitDeclarator(FlyweightParser.DeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#integer_type}.
	 * @param ctx the parse tree
	 */
	void enterInteger_type(FlyweightParser.Integer_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#integer_type}.
	 * @param ctx the parse tree
	 */
	void exitInteger_type(FlyweightParser.Integer_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#signed_integer_type}.
	 * @param ctx the parse tree
	 */
	void enterSigned_integer_type(FlyweightParser.Signed_integer_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#signed_integer_type}.
	 * @param ctx the parse tree
	 */
	void exitSigned_integer_type(FlyweightParser.Signed_integer_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#unsigned_integer_type}.
	 * @param ctx the parse tree
	 */
	void enterUnsigned_integer_type(FlyweightParser.Unsigned_integer_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#unsigned_integer_type}.
	 * @param ctx the parse tree
	 */
	void exitUnsigned_integer_type(FlyweightParser.Unsigned_integer_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int8_type}.
	 * @param ctx the parse tree
	 */
	void enterInt8_type(FlyweightParser.Int8_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int8_type}.
	 * @param ctx the parse tree
	 */
	void exitInt8_type(FlyweightParser.Int8_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int16_type}.
	 * @param ctx the parse tree
	 */
	void enterInt16_type(FlyweightParser.Int16_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int16_type}.
	 * @param ctx the parse tree
	 */
	void exitInt16_type(FlyweightParser.Int16_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int24_type}.
	 * @param ctx the parse tree
	 */
	void enterInt24_type(FlyweightParser.Int24_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int24_type}.
	 * @param ctx the parse tree
	 */
	void exitInt24_type(FlyweightParser.Int24_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int32_type}.
	 * @param ctx the parse tree
	 */
	void enterInt32_type(FlyweightParser.Int32_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int32_type}.
	 * @param ctx the parse tree
	 */
	void exitInt32_type(FlyweightParser.Int32_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int64_type}.
	 * @param ctx the parse tree
	 */
	void enterInt64_type(FlyweightParser.Int64_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int64_type}.
	 * @param ctx the parse tree
	 */
	void exitInt64_type(FlyweightParser.Int64_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint8_type}.
	 * @param ctx the parse tree
	 */
	void enterUint8_type(FlyweightParser.Uint8_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint8_type}.
	 * @param ctx the parse tree
	 */
	void exitUint8_type(FlyweightParser.Uint8_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint16_type}.
	 * @param ctx the parse tree
	 */
	void enterUint16_type(FlyweightParser.Uint16_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint16_type}.
	 * @param ctx the parse tree
	 */
	void exitUint16_type(FlyweightParser.Uint16_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint24_type}.
	 * @param ctx the parse tree
	 */
	void enterUint24_type(FlyweightParser.Uint24_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint24_type}.
	 * @param ctx the parse tree
	 */
	void exitUint24_type(FlyweightParser.Uint24_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint32_type}.
	 * @param ctx the parse tree
	 */
	void enterUint32_type(FlyweightParser.Uint32_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint32_type}.
	 * @param ctx the parse tree
	 */
	void exitUint32_type(FlyweightParser.Uint32_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint64_type}.
	 * @param ctx the parse tree
	 */
	void enterUint64_type(FlyweightParser.Uint64_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint64_type}.
	 * @param ctx the parse tree
	 */
	void exitUint64_type(FlyweightParser.Uint64_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#varuint32_type}.
	 * @param ctx the parse tree
	 */
	void enterVaruint32_type(FlyweightParser.Varuint32_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#varuint32_type}.
	 * @param ctx the parse tree
	 */
	void exitVaruint32_type(FlyweightParser.Varuint32_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#varuint32n_type}.
	 * @param ctx the parse tree
	 */
	void enterVaruint32n_type(FlyweightParser.Varuint32n_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#varuint32n_type}.
	 * @param ctx the parse tree
	 */
	void exitVaruint32n_type(FlyweightParser.Varuint32n_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#varint32_type}.
	 * @param ctx the parse tree
	 */
	void enterVarint32_type(FlyweightParser.Varint32_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#varint32_type}.
	 * @param ctx the parse tree
	 */
	void exitVarint32_type(FlyweightParser.Varint32_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#varint64_type}.
	 * @param ctx the parse tree
	 */
	void enterVarint64_type(FlyweightParser.Varint64_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#varint64_type}.
	 * @param ctx the parse tree
	 */
	void exitVarint64_type(FlyweightParser.Varint64_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#octets_type}.
	 * @param ctx the parse tree
	 */
	void enterOctets_type(FlyweightParser.Octets_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#octets_type}.
	 * @param ctx the parse tree
	 */
	void exitOctets_type(FlyweightParser.Octets_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#unbounded_octets_type}.
	 * @param ctx the parse tree
	 */
	void enterUnbounded_octets_type(FlyweightParser.Unbounded_octets_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#unbounded_octets_type}.
	 * @param ctx the parse tree
	 */
	void exitUnbounded_octets_type(FlyweightParser.Unbounded_octets_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_type}.
	 * @param ctx the parse tree
	 */
	void enterEnum_type(FlyweightParser.Enum_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_type}.
	 * @param ctx the parse tree
	 */
	void exitEnum_type(FlyweightParser.Enum_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_explicit_type}.
	 * @param ctx the parse tree
	 */
	void enterEnum_explicit_type(FlyweightParser.Enum_explicit_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_explicit_type}.
	 * @param ctx the parse tree
	 */
	void exitEnum_explicit_type(FlyweightParser.Enum_explicit_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_values}.
	 * @param ctx the parse tree
	 */
	void enterEnum_values(FlyweightParser.Enum_valuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_values}.
	 * @param ctx the parse tree
	 */
	void exitEnum_values(FlyweightParser.Enum_valuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_value_non_terminal}.
	 * @param ctx the parse tree
	 */
	void enterEnum_value_non_terminal(FlyweightParser.Enum_value_non_terminalContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_value_non_terminal}.
	 * @param ctx the parse tree
	 */
	void exitEnum_value_non_terminal(FlyweightParser.Enum_value_non_terminalContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_value_terminal}.
	 * @param ctx the parse tree
	 */
	void enterEnum_value_terminal(FlyweightParser.Enum_value_terminalContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_value_terminal}.
	 * @param ctx the parse tree
	 */
	void exitEnum_value_terminal(FlyweightParser.Enum_value_terminalContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_value}.
	 * @param ctx the parse tree
	 */
	void enterEnum_value(FlyweightParser.Enum_valueContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_value}.
	 * @param ctx the parse tree
	 */
	void exitEnum_value(FlyweightParser.Enum_valueContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#struct_type}.
	 * @param ctx the parse tree
	 */
	void enterStruct_type(FlyweightParser.Struct_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#struct_type}.
	 * @param ctx the parse tree
	 */
	void exitStruct_type(FlyweightParser.Struct_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#type_id}.
	 * @param ctx the parse tree
	 */
	void enterType_id(FlyweightParser.Type_idContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#type_id}.
	 * @param ctx the parse tree
	 */
	void exitType_id(FlyweightParser.Type_idContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#member_list}.
	 * @param ctx the parse tree
	 */
	void enterMember_list(FlyweightParser.Member_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#member_list}.
	 * @param ctx the parse tree
	 */
	void exitMember_list(FlyweightParser.Member_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#member}.
	 * @param ctx the parse tree
	 */
	void enterMember(FlyweightParser.MemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#member}.
	 * @param ctx the parse tree
	 */
	void exitMember(FlyweightParser.MemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint_member_with_default}.
	 * @param ctx the parse tree
	 */
	void enterUint_member_with_default(FlyweightParser.Uint_member_with_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint_member_with_default}.
	 * @param ctx the parse tree
	 */
	void exitUint_member_with_default(FlyweightParser.Uint_member_with_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int_member_with_default}.
	 * @param ctx the parse tree
	 */
	void enterInt_member_with_default(FlyweightParser.Int_member_with_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int_member_with_default}.
	 * @param ctx the parse tree
	 */
	void exitInt_member_with_default(FlyweightParser.Int_member_with_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string_member_with_default}.
	 * @param ctx the parse tree
	 */
	void enterString_member_with_default(FlyweightParser.String_member_with_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string_member_with_default}.
	 * @param ctx the parse tree
	 */
	void exitString_member_with_default(FlyweightParser.String_member_with_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string_member_with_null_default}.
	 * @param ctx the parse tree
	 */
	void enterString_member_with_null_default(FlyweightParser.String_member_with_null_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string_member_with_null_default}.
	 * @param ctx the parse tree
	 */
	void exitString_member_with_null_default(FlyweightParser.String_member_with_null_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#octets_member_with_default}.
	 * @param ctx the parse tree
	 */
	void enterOctets_member_with_default(FlyweightParser.Octets_member_with_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#octets_member_with_default}.
	 * @param ctx the parse tree
	 */
	void exitOctets_member_with_default(FlyweightParser.Octets_member_with_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#enum_member_with_default}.
	 * @param ctx the parse tree
	 */
	void enterEnum_member_with_default(FlyweightParser.Enum_member_with_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#enum_member_with_default}.
	 * @param ctx the parse tree
	 */
	void exitEnum_member_with_default(FlyweightParser.Enum_member_with_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#integer_array_member}.
	 * @param ctx the parse tree
	 */
	void enterInteger_array_member(FlyweightParser.Integer_array_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#integer_array_member}.
	 * @param ctx the parse tree
	 */
	void exitInteger_array_member(FlyweightParser.Integer_array_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#varint_array_member}.
	 * @param ctx the parse tree
	 */
	void enterVarint_array_member(FlyweightParser.Varint_array_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#varint_array_member}.
	 * @param ctx the parse tree
	 */
	void exitVarint_array_member(FlyweightParser.Varint_array_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#array_member}.
	 * @param ctx the parse tree
	 */
	void enterArray_member(FlyweightParser.Array_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#array_member}.
	 * @param ctx the parse tree
	 */
	void exitArray_member(FlyweightParser.Array_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#default_null}.
	 * @param ctx the parse tree
	 */
	void enterDefault_null(FlyweightParser.Default_nullContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#default_null}.
	 * @param ctx the parse tree
	 */
	void exitDefault_null(FlyweightParser.Default_nullContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_type}.
	 * @param ctx the parse tree
	 */
	void enterList_type(FlyweightParser.List_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_type}.
	 * @param ctx the parse tree
	 */
	void exitList_type(FlyweightParser.List_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_params}.
	 * @param ctx the parse tree
	 */
	void enterList_params(FlyweightParser.List_paramsContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_params}.
	 * @param ctx the parse tree
	 */
	void exitList_params(FlyweightParser.List_paramsContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_using}.
	 * @param ctx the parse tree
	 */
	void enterList_using(FlyweightParser.List_usingContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_using}.
	 * @param ctx the parse tree
	 */
	void exitList_using(FlyweightParser.List_usingContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_members}.
	 * @param ctx the parse tree
	 */
	void enterList_members(FlyweightParser.List_membersContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_members}.
	 * @param ctx the parse tree
	 */
	void exitList_members(FlyweightParser.List_membersContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_member}.
	 * @param ctx the parse tree
	 */
	void enterList_member(FlyweightParser.List_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_member}.
	 * @param ctx the parse tree
	 */
	void exitList_member(FlyweightParser.List_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#non_primitive_member_with_default}.
	 * @param ctx the parse tree
	 */
	void enterNon_primitive_member_with_default(FlyweightParser.Non_primitive_member_with_defaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#non_primitive_member_with_default}.
	 * @param ctx the parse tree
	 */
	void exitNon_primitive_member_with_default(FlyweightParser.Non_primitive_member_with_defaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_unbounded_member}.
	 * @param ctx the parse tree
	 */
	void enterList_unbounded_member(FlyweightParser.List_unbounded_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_unbounded_member}.
	 * @param ctx the parse tree
	 */
	void exitList_unbounded_member(FlyweightParser.List_unbounded_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#unbounded_member}.
	 * @param ctx the parse tree
	 */
	void enterUnbounded_member(FlyweightParser.Unbounded_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#unbounded_member}.
	 * @param ctx the parse tree
	 */
	void exitUnbounded_member(FlyweightParser.Unbounded_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#unbounded_octets_member}.
	 * @param ctx the parse tree
	 */
	void enterUnbounded_octets_member(FlyweightParser.Unbounded_octets_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#unbounded_octets_member}.
	 * @param ctx the parse tree
	 */
	void exitUnbounded_octets_member(FlyweightParser.Unbounded_octets_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#member_with_parametric_type}.
	 * @param ctx the parse tree
	 */
	void enterMember_with_parametric_type(FlyweightParser.Member_with_parametric_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#member_with_parametric_type}.
	 * @param ctx the parse tree
	 */
	void exitMember_with_parametric_type(FlyweightParser.Member_with_parametric_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#map_type}.
	 * @param ctx the parse tree
	 */
	void enterMap_type(FlyweightParser.Map_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#map_type}.
	 * @param ctx the parse tree
	 */
	void exitMap_type(FlyweightParser.Map_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#union_type}.
	 * @param ctx the parse tree
	 */
	void enterUnion_type(FlyweightParser.Union_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#union_type}.
	 * @param ctx the parse tree
	 */
	void exitUnion_type(FlyweightParser.Union_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#case_list}.
	 * @param ctx the parse tree
	 */
	void enterCase_list(FlyweightParser.Case_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#case_list}.
	 * @param ctx the parse tree
	 */
	void exitCase_list(FlyweightParser.Case_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#case_member}.
	 * @param ctx the parse tree
	 */
	void enterCase_member(FlyweightParser.Case_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#case_member}.
	 * @param ctx the parse tree
	 */
	void exitCase_member(FlyweightParser.Case_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_type}.
	 * @param ctx the parse tree
	 */
	void enterVariant_type(FlyweightParser.Variant_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_type}.
	 * @param ctx the parse tree
	 */
	void exitVariant_type(FlyweightParser.Variant_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#kind}.
	 * @param ctx the parse tree
	 */
	void enterKind(FlyweightParser.KindContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#kind}.
	 * @param ctx the parse tree
	 */
	void exitKind(FlyweightParser.KindContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_of_type}.
	 * @param ctx the parse tree
	 */
	void enterVariant_of_type(FlyweightParser.Variant_of_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_of_type}.
	 * @param ctx the parse tree
	 */
	void exitVariant_of_type(FlyweightParser.Variant_of_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_case_list}.
	 * @param ctx the parse tree
	 */
	void enterVariant_case_list(FlyweightParser.Variant_case_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_case_list}.
	 * @param ctx the parse tree
	 */
	void exitVariant_case_list(FlyweightParser.Variant_case_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_case_list_without_of}.
	 * @param ctx the parse tree
	 */
	void enterVariant_case_list_without_of(FlyweightParser.Variant_case_list_without_ofContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_case_list_without_of}.
	 * @param ctx the parse tree
	 */
	void exitVariant_case_list_without_of(FlyweightParser.Variant_case_list_without_ofContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_case_member}.
	 * @param ctx the parse tree
	 */
	void enterVariant_case_member(FlyweightParser.Variant_case_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_case_member}.
	 * @param ctx the parse tree
	 */
	void exitVariant_case_member(FlyweightParser.Variant_case_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_case_member_no_type}.
	 * @param ctx the parse tree
	 */
	void enterVariant_case_member_no_type(FlyweightParser.Variant_case_member_no_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_case_member_no_type}.
	 * @param ctx the parse tree
	 */
	void exitVariant_case_member_no_type(FlyweightParser.Variant_case_member_no_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_case_member_without_of}.
	 * @param ctx the parse tree
	 */
	void enterVariant_case_member_without_of(FlyweightParser.Variant_case_member_without_ofContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_case_member_without_of}.
	 * @param ctx the parse tree
	 */
	void exitVariant_case_member_without_of(FlyweightParser.Variant_case_member_without_ofContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_case_value}.
	 * @param ctx the parse tree
	 */
	void enterVariant_case_value(FlyweightParser.Variant_case_valueContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_case_value}.
	 * @param ctx the parse tree
	 */
	void exitVariant_case_value(FlyweightParser.Variant_case_valueContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_member}.
	 * @param ctx the parse tree
	 */
	void enterVariant_member(FlyweightParser.Variant_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_member}.
	 * @param ctx the parse tree
	 */
	void exitVariant_member(FlyweightParser.Variant_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_member_without_of}.
	 * @param ctx the parse tree
	 */
	void enterVariant_member_without_of(FlyweightParser.Variant_member_without_ofContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_member_without_of}.
	 * @param ctx the parse tree
	 */
	void exitVariant_member_without_of(FlyweightParser.Variant_member_without_ofContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#defined_variant_member}.
	 * @param ctx the parse tree
	 */
	void enterDefined_variant_member(FlyweightParser.Defined_variant_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#defined_variant_member}.
	 * @param ctx the parse tree
	 */
	void exitDefined_variant_member(FlyweightParser.Defined_variant_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#defined_variant_member_with_parametric_type}.
	 * @param ctx the parse tree
	 */
	void enterDefined_variant_member_with_parametric_type(FlyweightParser.Defined_variant_member_with_parametric_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#defined_variant_member_with_parametric_type}.
	 * @param ctx the parse tree
	 */
	void exitDefined_variant_member_with_parametric_type(FlyweightParser.Defined_variant_member_with_parametric_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_list_member}.
	 * @param ctx the parse tree
	 */
	void enterVariant_list_member(FlyweightParser.Variant_list_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_list_member}.
	 * @param ctx the parse tree
	 */
	void exitVariant_list_member(FlyweightParser.Variant_list_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_array_member}.
	 * @param ctx the parse tree
	 */
	void enterVariant_array_member(FlyweightParser.Variant_array_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_array_member}.
	 * @param ctx the parse tree
	 */
	void exitVariant_array_member(FlyweightParser.Variant_array_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_map_member}.
	 * @param ctx the parse tree
	 */
	void enterVariant_map_member(FlyweightParser.Variant_map_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_map_member}.
	 * @param ctx the parse tree
	 */
	void exitVariant_map_member(FlyweightParser.Variant_map_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_octets_member}.
	 * @param ctx the parse tree
	 */
	void enterVariant_octets_member(FlyweightParser.Variant_octets_memberContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_octets_member}.
	 * @param ctx the parse tree
	 */
	void exitVariant_octets_member(FlyweightParser.Variant_octets_memberContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#typedef_type}.
	 * @param ctx the parse tree
	 */
	void enterTypedef_type(FlyweightParser.Typedef_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#typedef_type}.
	 * @param ctx the parse tree
	 */
	void exitTypedef_type(FlyweightParser.Typedef_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#array_type}.
	 * @param ctx the parse tree
	 */
	void enterArray_type(FlyweightParser.Array_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#array_type}.
	 * @param ctx the parse tree
	 */
	void exitArray_type(FlyweightParser.Array_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#map_keyword}.
	 * @param ctx the parse tree
	 */
	void enterMap_keyword(FlyweightParser.Map_keywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#map_keyword}.
	 * @param ctx the parse tree
	 */
	void exitMap_keyword(FlyweightParser.Map_keywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string_type}.
	 * @param ctx the parse tree
	 */
	void enterString_type(FlyweightParser.String_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string_type}.
	 * @param ctx the parse tree
	 */
	void exitString_type(FlyweightParser.String_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string8_type}.
	 * @param ctx the parse tree
	 */
	void enterString8_type(FlyweightParser.String8_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string8_type}.
	 * @param ctx the parse tree
	 */
	void exitString8_type(FlyweightParser.String8_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string16_type}.
	 * @param ctx the parse tree
	 */
	void enterString16_type(FlyweightParser.String16_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string16_type}.
	 * @param ctx the parse tree
	 */
	void exitString16_type(FlyweightParser.String16_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string32_type}.
	 * @param ctx the parse tree
	 */
	void enterString32_type(FlyweightParser.String32_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string32_type}.
	 * @param ctx the parse tree
	 */
	void exitString32_type(FlyweightParser.String32_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#varstring_type}.
	 * @param ctx the parse tree
	 */
	void enterVarstring_type(FlyweightParser.Varstring_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#varstring_type}.
	 * @param ctx the parse tree
	 */
	void exitVarstring_type(FlyweightParser.Varstring_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#list_keyword}.
	 * @param ctx the parse tree
	 */
	void enterList_keyword(FlyweightParser.List_keywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#list_keyword}.
	 * @param ctx the parse tree
	 */
	void exitList_keyword(FlyweightParser.List_keywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#array_keyword}.
	 * @param ctx the parse tree
	 */
	void enterArray_keyword(FlyweightParser.Array_keywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#array_keyword}.
	 * @param ctx the parse tree
	 */
	void exitArray_keyword(FlyweightParser.Array_keywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#octets_keyword}.
	 * @param ctx the parse tree
	 */
	void enterOctets_keyword(FlyweightParser.Octets_keywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#octets_keyword}.
	 * @param ctx the parse tree
	 */
	void exitOctets_keyword(FlyweightParser.Octets_keywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#int_literal}.
	 * @param ctx the parse tree
	 */
	void enterInt_literal(FlyweightParser.Int_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#int_literal}.
	 * @param ctx the parse tree
	 */
	void exitInt_literal(FlyweightParser.Int_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#uint_literal}.
	 * @param ctx the parse tree
	 */
	void enterUint_literal(FlyweightParser.Uint_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#uint_literal}.
	 * @param ctx the parse tree
	 */
	void exitUint_literal(FlyweightParser.Uint_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#string_literal}.
	 * @param ctx the parse tree
	 */
	void enterString_literal(FlyweightParser.String_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#string_literal}.
	 * @param ctx the parse tree
	 */
	void exitString_literal(FlyweightParser.String_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlyweightParser#variant_int_literal}.
	 * @param ctx the parse tree
	 */
	void enterVariant_int_literal(FlyweightParser.Variant_int_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlyweightParser#variant_int_literal}.
	 * @param ctx the parse tree
	 */
	void exitVariant_int_literal(FlyweightParser.Variant_int_literalContext ctx);
}