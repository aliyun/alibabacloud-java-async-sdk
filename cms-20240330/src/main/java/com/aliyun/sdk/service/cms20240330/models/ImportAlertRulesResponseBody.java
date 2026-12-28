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
 * {@link ImportAlertRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ImportAlertRulesResponseBody</p>
 */
public class ImportAlertRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Object data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private ImportAlertRulesResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ImportAlertRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Object getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Object data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ImportAlertRulesResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business response code in the response body. The value is 200 when batch processing results are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The processing results of the current batch import. total is the number of rules processed individually, successCount is the number of successful imports, skippedCount is the number of skipped or failed rules, and results contains the individual processing results.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;total&quot;:1,&quot;successCount&quot;:1,&quot;skippedCount&quot;:0,&quot;results&quot;:[{&quot;ruleName&quot;:&quot;[node-alerts] HighCpuUsage&quot;,&quot;ruleId&quot;:&quot;2e3a241a-2b97-4d30-8454-4087ac104a5e&quot;,&quot;errorInfo&quot;:&quot;Imported successfully&quot;,&quot;success&quot;:true}]}</p>
         */
        public Builder data(Object data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error description when the entire batch import fails. An example is the field-level error cause when the rule list is empty, which corresponds to ParameterInvalid (HTTP 400). The final prompt from the gateway may include a prefix. This field is omitted when batch results are returned normally. For the processing description of a single rule, see data.results[].errorInfo.</p>
         * 
         * <strong>example:</strong>
         * <p>No rules to import</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>6B175268-4F7A-4C18-9B2A-3D56E259F0C1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the batch import request successfully returned processing results. When the value is true, you can check data.results[].success to confirm whether each rule was imported successfully.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ImportAlertRulesResponseBody build() {
            return new ImportAlertRulesResponseBody(this);
        } 

    } 

}
