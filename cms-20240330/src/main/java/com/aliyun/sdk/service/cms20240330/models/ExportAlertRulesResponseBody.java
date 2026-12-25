// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ExportAlertRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ExportAlertRulesResponseBody</p>
 */
public class ExportAlertRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<?> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ExportAlertRulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExportAlertRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<?> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<?> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ExportAlertRulesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of exported alert rules. Each element is a JSON object that represents a rule. If no rules are found, an empty array is returned.</p>
         */
        public Builder data(java.util.List<?> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>8d79aa18-21f9-4ff5-a6ec-ca4fd88cb718</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ExportAlertRulesResponseBody build() {
            return new ExportAlertRulesResponseBody(this);
        } 

    } 

}
