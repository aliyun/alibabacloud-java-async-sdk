// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nas20170626.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSpecificationsResponseBody</p>
 */
public class DescribeSpecificationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Specifications")
    private Specifications specifications;

    private DescribeSpecificationsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.specifications = builder.specifications;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSpecificationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return specifications
     */
    public Specifications getSpecifications() {
        return this.specifications;
    }

    public static final class Builder {
        private String requestId; 
        private Specifications specifications; 

        private Builder() {
        } 

        private Builder(DescribeSpecificationsResponseBody model) {
            this.requestId = model.requestId;
            this.specifications = model.specifications;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>BC7C825C-5F65-4B56-BEF6-98C56C7C****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The collection of available specification configurations.</p>
         */
        public Builder specifications(Specifications specifications) {
            this.specifications = specifications;
            return this;
        }

        public DescribeSpecificationsResponseBody build() {
            return new DescribeSpecificationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Condition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionName")
        private String conditionName;

        @com.aliyun.core.annotation.NameInMap("ConditionOption")
        private String conditionOption;

        private Condition(Builder builder) {
            this.conditionName = builder.conditionName;
            this.conditionOption = builder.conditionOption;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Condition create() {
            return builder().build();
        }

        /**
         * @return conditionName
         */
        public String getConditionName() {
            return this.conditionName;
        }

        /**
         * @return conditionOption
         */
        public String getConditionOption() {
            return this.conditionOption;
        }

        public static final class Builder {
            private String conditionName; 
            private String conditionOption; 

            private Builder() {
            } 

            private Builder(Condition model) {
                this.conditionName = model.conditionName;
                this.conditionOption = model.conditionOption;
            } 

            /**
             * ConditionName.
             */
            public Builder conditionName(String conditionName) {
                this.conditionName = conditionName;
                return this;
            }

            /**
             * ConditionOption.
             */
            public Builder conditionOption(String conditionOption) {
                this.conditionOption = conditionOption;
                return this;
            }

            public Condition build() {
                return new Condition(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class InvisibleCondition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Condition")
        private java.util.List<Condition> condition;

        private InvisibleCondition(Builder builder) {
            this.condition = builder.condition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InvisibleCondition create() {
            return builder().build();
        }

        /**
         * @return condition
         */
        public java.util.List<Condition> getCondition() {
            return this.condition;
        }

        public static final class Builder {
            private java.util.List<Condition> condition; 

            private Builder() {
            } 

            private Builder(InvisibleCondition model) {
                this.condition = model.condition;
            } 

            /**
             * Condition.
             */
            public Builder condition(java.util.List<Condition> condition) {
                this.condition = condition;
                return this;
            }

            public InvisibleCondition build() {
                return new InvisibleCondition(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Invisible extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Condition")
        private InvisibleCondition condition;

        private Invisible(Builder builder) {
            this.condition = builder.condition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Invisible create() {
            return builder().build();
        }

        /**
         * @return condition
         */
        public InvisibleCondition getCondition() {
            return this.condition;
        }

        public static final class Builder {
            private InvisibleCondition condition; 

            private Builder() {
            } 

            private Builder(Invisible model) {
                this.condition = model.condition;
            } 

            /**
             * Condition.
             */
            public Builder condition(InvisibleCondition condition) {
                this.condition = condition;
                return this;
            }

            public Invisible build() {
                return new Invisible(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class SpecificationInvisible extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Invisible")
        private java.util.List<Invisible> invisible;

        private SpecificationInvisible(Builder builder) {
            this.invisible = builder.invisible;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpecificationInvisible create() {
            return builder().build();
        }

        /**
         * @return invisible
         */
        public java.util.List<Invisible> getInvisible() {
            return this.invisible;
        }

        public static final class Builder {
            private java.util.List<Invisible> invisible; 

            private Builder() {
            } 

            private Builder(SpecificationInvisible model) {
                this.invisible = model.invisible;
            } 

            /**
             * Invisible.
             */
            public Builder invisible(java.util.List<Invisible> invisible) {
                this.invisible = invisible;
                return this;
            }

            public SpecificationInvisible build() {
                return new SpecificationInvisible(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Option extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Option")
        private java.util.List<String> option;

        private Option(Builder builder) {
            this.option = builder.option;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Option create() {
            return builder().build();
        }

        /**
         * @return option
         */
        public java.util.List<String> getOption() {
            return this.option;
        }

        public static final class Builder {
            private java.util.List<String> option; 

            private Builder() {
            } 

            private Builder(Option model) {
                this.option = model.option;
            } 

            /**
             * Option.
             */
            public Builder option(java.util.List<String> option) {
                this.option = option;
                return this;
            }

            public Option build() {
                return new Option(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Key extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Option")
        private Option option;

        private Key(Builder builder) {
            this.name = builder.name;
            this.option = builder.option;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Key create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return option
         */
        public Option getOption() {
            return this.option;
        }

        public static final class Builder {
            private String name; 
            private Option option; 

            private Builder() {
            } 

            private Builder(Key model) {
                this.name = model.name;
                this.option = model.option;
            } 

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Option.
             */
            public Builder option(Option option) {
                this.option = option;
                return this;
            }

            public Key build() {
                return new Key(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class ConditionCondition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionName")
        private String conditionName;

        @com.aliyun.core.annotation.NameInMap("ConditionOption")
        private String conditionOption;

        private ConditionCondition(Builder builder) {
            this.conditionName = builder.conditionName;
            this.conditionOption = builder.conditionOption;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConditionCondition create() {
            return builder().build();
        }

        /**
         * @return conditionName
         */
        public String getConditionName() {
            return this.conditionName;
        }

        /**
         * @return conditionOption
         */
        public String getConditionOption() {
            return this.conditionOption;
        }

        public static final class Builder {
            private String conditionName; 
            private String conditionOption; 

            private Builder() {
            } 

            private Builder(ConditionCondition model) {
                this.conditionName = model.conditionName;
                this.conditionOption = model.conditionOption;
            } 

            /**
             * ConditionName.
             */
            public Builder conditionName(String conditionName) {
                this.conditionName = conditionName;
                return this;
            }

            /**
             * ConditionOption.
             */
            public Builder conditionOption(String conditionOption) {
                this.conditionOption = conditionOption;
                return this;
            }

            public ConditionCondition build() {
                return new ConditionCondition(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class OverrideCondition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Condition")
        private java.util.List<ConditionCondition> condition;

        private OverrideCondition(Builder builder) {
            this.condition = builder.condition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverrideCondition create() {
            return builder().build();
        }

        /**
         * @return condition
         */
        public java.util.List<ConditionCondition> getCondition() {
            return this.condition;
        }

        public static final class Builder {
            private java.util.List<ConditionCondition> condition; 

            private Builder() {
            } 

            private Builder(OverrideCondition model) {
                this.condition = model.condition;
            } 

            /**
             * Condition.
             */
            public Builder condition(java.util.List<ConditionCondition> condition) {
                this.condition = condition;
                return this;
            }

            public OverrideCondition build() {
                return new OverrideCondition(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class OverrideOption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Option")
        private java.util.List<String> option;

        private OverrideOption(Builder builder) {
            this.option = builder.option;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverrideOption create() {
            return builder().build();
        }

        /**
         * @return option
         */
        public java.util.List<String> getOption() {
            return this.option;
        }

        public static final class Builder {
            private java.util.List<String> option; 

            private Builder() {
            } 

            private Builder(OverrideOption model) {
                this.option = model.option;
            } 

            /**
             * Option.
             */
            public Builder option(java.util.List<String> option) {
                this.option = option;
                return this;
            }

            public OverrideOption build() {
                return new OverrideOption(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Override extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Condition")
        private OverrideCondition condition;

        @com.aliyun.core.annotation.NameInMap("Option")
        private OverrideOption option;

        private Override(Builder builder) {
            this.condition = builder.condition;
            this.option = builder.option;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Override create() {
            return builder().build();
        }

        /**
         * @return condition
         */
        public OverrideCondition getCondition() {
            return this.condition;
        }

        /**
         * @return option
         */
        public OverrideOption getOption() {
            return this.option;
        }

        public static final class Builder {
            private OverrideCondition condition; 
            private OverrideOption option; 

            private Builder() {
            } 

            private Builder(Override model) {
                this.condition = model.condition;
                this.option = model.option;
            } 

            /**
             * Condition.
             */
            public Builder condition(OverrideCondition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * Option.
             */
            public Builder option(OverrideOption option) {
                this.option = option;
                return this;
            }

            public Override build() {
                return new Override(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class SpecificationOverride extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Override")
        private java.util.List<Override> override;

        private SpecificationOverride(Builder builder) {
            this.override = builder.override;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpecificationOverride create() {
            return builder().build();
        }

        /**
         * @return override
         */
        public java.util.List<Override> getOverride() {
            return this.override;
        }

        public static final class Builder {
            private java.util.List<Override> override; 

            private Builder() {
            } 

            private Builder(SpecificationOverride model) {
                this.override = model.override;
            } 

            /**
             * Override.
             */
            public Builder override(java.util.List<Override> override) {
                this.override = override;
                return this;
            }

            public SpecificationOverride build() {
                return new SpecificationOverride(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Value extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Value")
        private java.util.List<String> value;

        private Value(Builder builder) {
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Value create() {
            return builder().build();
        }

        /**
         * @return value
         */
        public java.util.List<String> getValue() {
            return this.value;
        }

        public static final class Builder {
            private java.util.List<String> value; 

            private Builder() {
            } 

            private Builder(Value model) {
                this.value = model.value;
            } 

            /**
             * Value.
             */
            public Builder value(java.util.List<String> value) {
                this.value = value;
                return this;
            }

            public Value build() {
                return new Value(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class RelationShip extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Value value;

        private RelationShip(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RelationShip create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public Value getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private Value value; 

            private Builder() {
            } 

            private Builder(RelationShip model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * Key.
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(Value value) {
                this.value = value;
                return this;
            }

            public RelationShip build() {
                return new RelationShip(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class RelationRelationShip extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RelationShip")
        private java.util.List<RelationShip> relationShip;

        private RelationRelationShip(Builder builder) {
            this.relationShip = builder.relationShip;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RelationRelationShip create() {
            return builder().build();
        }

        /**
         * @return relationShip
         */
        public java.util.List<RelationShip> getRelationShip() {
            return this.relationShip;
        }

        public static final class Builder {
            private java.util.List<RelationShip> relationShip; 

            private Builder() {
            } 

            private Builder(RelationRelationShip model) {
                this.relationShip = model.relationShip;
            } 

            /**
             * RelationShip.
             */
            public Builder relationShip(java.util.List<RelationShip> relationShip) {
                this.relationShip = relationShip;
                return this;
            }

            public RelationRelationShip build() {
                return new RelationRelationShip(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Relation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RelationName")
        private String relationName;

        @com.aliyun.core.annotation.NameInMap("RelationShip")
        private RelationRelationShip relationShip;

        private Relation(Builder builder) {
            this.relationName = builder.relationName;
            this.relationShip = builder.relationShip;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Relation create() {
            return builder().build();
        }

        /**
         * @return relationName
         */
        public String getRelationName() {
            return this.relationName;
        }

        /**
         * @return relationShip
         */
        public RelationRelationShip getRelationShip() {
            return this.relationShip;
        }

        public static final class Builder {
            private String relationName; 
            private RelationRelationShip relationShip; 

            private Builder() {
            } 

            private Builder(Relation model) {
                this.relationName = model.relationName;
                this.relationShip = model.relationShip;
            } 

            /**
             * RelationName.
             */
            public Builder relationName(String relationName) {
                this.relationName = relationName;
                return this;
            }

            /**
             * RelationShip.
             */
            public Builder relationShip(RelationRelationShip relationShip) {
                this.relationShip = relationShip;
                return this;
            }

            public Relation build() {
                return new Relation(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class SpecificationRelation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Relation")
        private java.util.List<Relation> relation;

        private SpecificationRelation(Builder builder) {
            this.relation = builder.relation;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpecificationRelation create() {
            return builder().build();
        }

        /**
         * @return relation
         */
        public java.util.List<Relation> getRelation() {
            return this.relation;
        }

        public static final class Builder {
            private java.util.List<Relation> relation; 

            private Builder() {
            } 

            private Builder(SpecificationRelation model) {
                this.relation = model.relation;
            } 

            /**
             * Relation.
             */
            public Builder relation(java.util.List<Relation> relation) {
                this.relation = relation;
                return this;
            }

            public SpecificationRelation build() {
                return new SpecificationRelation(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Parameter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ParameterName")
        private String parameterName;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private Parameter(Builder builder) {
            this.parameterName = builder.parameterName;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameter create() {
            return builder().build();
        }

        /**
         * @return parameterName
         */
        public String getParameterName() {
            return this.parameterName;
        }

        /**
         * @return value
         */
        public Long getValue() {
            return this.value;
        }

        public static final class Builder {
            private String parameterName; 
            private Long value; 

            private Builder() {
            } 

            private Builder(Parameter model) {
                this.parameterName = model.parameterName;
                this.value = model.value;
            } 

            /**
             * ParameterName.
             */
            public Builder parameterName(String parameterName) {
                this.parameterName = parameterName;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public Parameter build() {
                return new Parameter(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class DefinitionParameter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Parameter")
        private java.util.List<Parameter> parameter;

        private DefinitionParameter(Builder builder) {
            this.parameter = builder.parameter;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DefinitionParameter create() {
            return builder().build();
        }

        /**
         * @return parameter
         */
        public java.util.List<Parameter> getParameter() {
            return this.parameter;
        }

        public static final class Builder {
            private java.util.List<Parameter> parameter; 

            private Builder() {
            } 

            private Builder(DefinitionParameter model) {
                this.parameter = model.parameter;
            } 

            /**
             * Parameter.
             */
            public Builder parameter(java.util.List<Parameter> parameter) {
                this.parameter = parameter;
                return this;
            }

            public DefinitionParameter build() {
                return new DefinitionParameter(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Definition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OptionName")
        private String optionName;

        @com.aliyun.core.annotation.NameInMap("Parameter")
        private DefinitionParameter parameter;

        private Definition(Builder builder) {
            this.optionName = builder.optionName;
            this.parameter = builder.parameter;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Definition create() {
            return builder().build();
        }

        /**
         * @return optionName
         */
        public String getOptionName() {
            return this.optionName;
        }

        /**
         * @return parameter
         */
        public DefinitionParameter getParameter() {
            return this.parameter;
        }

        public static final class Builder {
            private String optionName; 
            private DefinitionParameter parameter; 

            private Builder() {
            } 

            private Builder(Definition model) {
                this.optionName = model.optionName;
                this.parameter = model.parameter;
            } 

            /**
             * OptionName.
             */
            public Builder optionName(String optionName) {
                this.optionName = optionName;
                return this;
            }

            /**
             * Parameter.
             */
            public Builder parameter(DefinitionParameter parameter) {
                this.parameter = parameter;
                return this;
            }

            public Definition build() {
                return new Definition(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class ValueDefinition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Definition")
        private java.util.List<Definition> definition;

        private ValueDefinition(Builder builder) {
            this.definition = builder.definition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ValueDefinition create() {
            return builder().build();
        }

        /**
         * @return definition
         */
        public java.util.List<Definition> getDefinition() {
            return this.definition;
        }

        public static final class Builder {
            private java.util.List<Definition> definition; 

            private Builder() {
            } 

            private Builder(ValueDefinition model) {
                this.definition = model.definition;
            } 

            /**
             * Definition.
             */
            public Builder definition(java.util.List<Definition> definition) {
                this.definition = definition;
                return this;
            }

            public ValueDefinition build() {
                return new ValueDefinition(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class ValueOption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Option")
        private java.util.List<String> option;

        private ValueOption(Builder builder) {
            this.option = builder.option;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ValueOption create() {
            return builder().build();
        }

        /**
         * @return option
         */
        public java.util.List<String> getOption() {
            return this.option;
        }

        public static final class Builder {
            private java.util.List<String> option; 

            private Builder() {
            } 

            private Builder(ValueOption model) {
                this.option = model.option;
            } 

            /**
             * Option.
             */
            public Builder option(java.util.List<String> option) {
                this.option = option;
                return this;
            }

            public ValueOption build() {
                return new ValueOption(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class SpecificationValue extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Definition")
        private ValueDefinition definition;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Option")
        private ValueOption option;

        private SpecificationValue(Builder builder) {
            this.definition = builder.definition;
            this.name = builder.name;
            this.option = builder.option;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpecificationValue create() {
            return builder().build();
        }

        /**
         * @return definition
         */
        public ValueDefinition getDefinition() {
            return this.definition;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return option
         */
        public ValueOption getOption() {
            return this.option;
        }

        public static final class Builder {
            private ValueDefinition definition; 
            private String name; 
            private ValueOption option; 

            private Builder() {
            } 

            private Builder(SpecificationValue model) {
                this.definition = model.definition;
                this.name = model.name;
                this.option = model.option;
            } 

            /**
             * Definition.
             */
            public Builder definition(ValueDefinition definition) {
                this.definition = definition;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Option.
             */
            public Builder option(ValueOption option) {
                this.option = option;
                return this;
            }

            public SpecificationValue build() {
                return new SpecificationValue(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Specification extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Invisible")
        private SpecificationInvisible invisible;

        @com.aliyun.core.annotation.NameInMap("Key")
        private Key key;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Override")
        private SpecificationOverride override;

        @com.aliyun.core.annotation.NameInMap("Relation")
        private SpecificationRelation relation;

        @com.aliyun.core.annotation.NameInMap("Value")
        private SpecificationValue value;

        private Specification(Builder builder) {
            this.invisible = builder.invisible;
            this.key = builder.key;
            this.name = builder.name;
            this.override = builder.override;
            this.relation = builder.relation;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Specification create() {
            return builder().build();
        }

        /**
         * @return invisible
         */
        public SpecificationInvisible getInvisible() {
            return this.invisible;
        }

        /**
         * @return key
         */
        public Key getKey() {
            return this.key;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return override
         */
        public SpecificationOverride getOverride() {
            return this.override;
        }

        /**
         * @return relation
         */
        public SpecificationRelation getRelation() {
            return this.relation;
        }

        /**
         * @return value
         */
        public SpecificationValue getValue() {
            return this.value;
        }

        public static final class Builder {
            private SpecificationInvisible invisible; 
            private Key key; 
            private String name; 
            private SpecificationOverride override; 
            private SpecificationRelation relation; 
            private SpecificationValue value; 

            private Builder() {
            } 

            private Builder(Specification model) {
                this.invisible = model.invisible;
                this.key = model.key;
                this.name = model.name;
                this.override = model.override;
                this.relation = model.relation;
                this.value = model.value;
            } 

            /**
             * Invisible.
             */
            public Builder invisible(SpecificationInvisible invisible) {
                this.invisible = invisible;
                return this;
            }

            /**
             * Key.
             */
            public Builder key(Key key) {
                this.key = key;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Override.
             */
            public Builder override(SpecificationOverride override) {
                this.override = override;
                return this;
            }

            /**
             * Relation.
             */
            public Builder relation(SpecificationRelation relation) {
                this.relation = relation;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(SpecificationValue value) {
                this.value = value;
                return this;
            }

            public Specification build() {
                return new Specification(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class SpecificationsSpecification extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Specification")
        private java.util.List<Specification> specification;

        private SpecificationsSpecification(Builder builder) {
            this.specification = builder.specification;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpecificationsSpecification create() {
            return builder().build();
        }

        /**
         * @return specification
         */
        public java.util.List<Specification> getSpecification() {
            return this.specification;
        }

        public static final class Builder {
            private java.util.List<Specification> specification; 

            private Builder() {
            } 

            private Builder(SpecificationsSpecification model) {
                this.specification = model.specification;
            } 

            /**
             * Specification.
             */
            public Builder specification(java.util.List<Specification> specification) {
                this.specification = specification;
                return this;
            }

            public SpecificationsSpecification build() {
                return new SpecificationsSpecification(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSpecificationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSpecificationsResponseBody</p>
     */
    public static class Specifications extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Specification")
        private SpecificationsSpecification specification;

        private Specifications(Builder builder) {
            this.specification = builder.specification;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Specifications create() {
            return builder().build();
        }

        /**
         * @return specification
         */
        public SpecificationsSpecification getSpecification() {
            return this.specification;
        }

        public static final class Builder {
            private SpecificationsSpecification specification; 

            private Builder() {
            } 

            private Builder(Specifications model) {
                this.specification = model.specification;
            } 

            /**
             * Specification.
             */
            public Builder specification(SpecificationsSpecification specification) {
                this.specification = specification;
                return this;
            }

            public Specifications build() {
                return new Specifications(this);
            } 

        } 

    }
}
