// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link EvaluatorVariableExtractorMappingValue} extends {@link TeaModel}
 *
 * <p>EvaluatorVariableExtractorMappingValue</p>
 */
public class EvaluatorVariableExtractorMappingValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("originField")
    private String originField;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("expression")
    private String expression;

    private EvaluatorVariableExtractorMappingValue(Builder builder) {
        this.originField = builder.originField;
        this.type = builder.type;
        this.expression = builder.expression;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EvaluatorVariableExtractorMappingValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return originField
     */
    public String getOriginField() {
        return this.originField;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return expression
     */
    public String getExpression() {
        return this.expression;
    }

    public static final class Builder {
        private String originField; 
        private String type; 
        private String expression; 

        private Builder() {
        } 

        private Builder(EvaluatorVariableExtractorMappingValue model) {
            this.originField = model.originField;
            this.type = model.type;
            this.expression = model.expression;
        } 

        /**
         * <p>The evaluation data field to be extracted. The extraction expression applies to the content of this field. This parameter is required when saving the evaluation task. It can be omitted in the test run API and is inferred by the backend from the expression. Multiple variables can share the same source field.</p>
         * 
         * <strong>example:</strong>
         * <p>trace.output</p>
         */
        public Builder originField(String originField) {
            this.originField = originField;
            return this;
        }

        /**
         * <p>The extraction method. jsonpath indicates that values are retrieved from the JSON content of the field by using JSONPath. regex indicates that regular expression matching is performed on the full text of the field. If capturing groups are included, the first capturing group is retrieved. If no capturing groups are included, the entire matched segment is retrieved.</p>
         * 
         * <strong>example:</strong>
         * <p>jsonpath</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The extraction expression. The meaning is determined by type. If type is jsonpath, enter a JSONPath. You can write a relative path relative to originField (such as $.order.expected) or an absolute path starting from the root (such as $trace.output.order.expected). If type is regex, enter a regular expression. Note that backslashes must be escaped in JSON. The expression syntax is verified when saving. For regular expressions, RE2 compatibility is additionally verified. Syntax such as lookaheads, lookbehinds, backreferences, named groups, atomic groups, and possessive quantifiers is rejected.</p>
         * 
         * <strong>example:</strong>
         * <p>$.order.expected</p>
         */
        public Builder expression(String expression) {
            this.expression = expression;
            return this;
        }

        public EvaluatorVariableExtractorMappingValue build() {
            return new EvaluatorVariableExtractorMappingValue(this);
        } 

    } 

}
