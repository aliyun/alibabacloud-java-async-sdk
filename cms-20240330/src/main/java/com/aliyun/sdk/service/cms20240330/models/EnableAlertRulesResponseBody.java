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
 * {@link EnableAlertRulesResponseBody} extends {@link TeaModel}
 *
 * <p>EnableAlertRulesResponseBody</p>
 */
public class EnableAlertRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Integer data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private EnableAlertRulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableAlertRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Integer getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(EnableAlertRulesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The number of updated rules.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder data(Integer data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1E92F783-E057-58F1-BD5C-92DED088E7A5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public EnableAlertRulesResponseBody build() {
            return new EnableAlertRulesResponseBody(this);
        } 

    } 

}
