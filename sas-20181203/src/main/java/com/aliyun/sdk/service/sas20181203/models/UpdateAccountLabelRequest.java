// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateAccountLabelRequest} extends {@link RequestModel}
 *
 * <p>UpdateAccountLabelRequest</p>
 */
public class UpdateAccountLabelRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LabelSeries")
    @com.aliyun.core.annotation.Validation(required = true)
    private String labelSeries;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LabelTypes")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> labelTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Operation")
    @com.aliyun.core.annotation.Validation(required = true)
    private String operation;

    private UpdateAccountLabelRequest(Builder builder) {
        super(builder);
        this.labelSeries = builder.labelSeries;
        this.labelTypes = builder.labelTypes;
        this.operation = builder.operation;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAccountLabelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return labelSeries
     */
    public String getLabelSeries() {
        return this.labelSeries;
    }

    /**
     * @return labelTypes
     */
    public java.util.List<String> getLabelTypes() {
        return this.labelTypes;
    }

    /**
     * @return operation
     */
    public String getOperation() {
        return this.operation;
    }

    public static final class Builder extends Request.Builder<UpdateAccountLabelRequest, Builder> {
        private String labelSeries; 
        private java.util.List<String> labelTypes; 
        private String operation; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAccountLabelRequest request) {
            super(request);
            this.labelSeries = request.labelSeries;
            this.labelTypes = request.labelTypes;
            this.operation = request.operation;
        } 

        /**
         * <p>The label series, which serves as the label key. Known valid values:</p>
         * <ul>
         * <li><strong>SasTest</strong>: The label series for users in the public preview of attack surface management.</li>
         * <li><strong>CaasmTask</strong>: The label series for users who have run CAASM tasks.
         * The set of valid values is managed by dynamic configurations. The actual values are subject to the server.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SasTest</p>
         */
        public Builder labelSeries(String labelSeries) {
            this.putQueryParameter("LabelSeries", labelSeries);
            this.labelSeries = labelSeries;
            return this;
        }

        /**
         * <p>The list of label values. This parameter is used together with LabelSeries. You can specify up to 100 label values.</p>
         * <p>This parameter is required.</p>
         */
        public Builder labelTypes(java.util.List<String> labelTypes) {
            this.putQueryParameter("LabelTypes", labelTypes);
            this.labelTypes = labelTypes;
            return this;
        }

        /**
         * <p>The operation type. Valid values:</p>
         * <ul>
         * <li><strong>create</strong>: Creates a label.</li>
         * <li><strong>delete</strong>: Deletes a label.
         * The values are case-insensitive. If you specify other values, an invalid parameter error is returned.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>create</p>
         */
        public Builder operation(String operation) {
            this.putQueryParameter("Operation", operation);
            this.operation = operation;
            return this;
        }

        @Override
        public UpdateAccountLabelRequest build() {
            return new UpdateAccountLabelRequest(this);
        } 

    } 

}
