// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link DownloadControlMatchExpression} extends {@link TeaModel}
 *
 * <p>DownloadControlMatchExpression</p>
 */
public class DownloadControlMatchExpression extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Conditions")
    private java.util.List<DownloadControlMatchExpressionCondition> conditions;

    @com.aliyun.core.annotation.NameInMap("Formula")
    private String formula;

    private DownloadControlMatchExpression(Builder builder) {
        this.conditions = builder.conditions;
        this.formula = builder.formula;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlMatchExpression create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conditions
     */
    public java.util.List<DownloadControlMatchExpressionCondition> getConditions() {
        return this.conditions;
    }

    /**
     * @return formula
     */
    public String getFormula() {
        return this.formula;
    }

    public static final class Builder {
        private java.util.List<DownloadControlMatchExpressionCondition> conditions; 
        private String formula; 

        private Builder() {
        } 

        private Builder(DownloadControlMatchExpression model) {
            this.conditions = model.conditions;
            this.formula = model.formula;
        } 

        /**
         * Conditions.
         */
        public Builder conditions(java.util.List<DownloadControlMatchExpressionCondition> conditions) {
            this.conditions = conditions;
            return this;
        }

        /**
         * Formula.
         */
        public Builder formula(String formula) {
            this.formula = formula;
            return this;
        }

        public DownloadControlMatchExpression build() {
            return new DownloadControlMatchExpression(this);
        } 

    } 

}
