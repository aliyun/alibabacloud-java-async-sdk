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
 * {@link DisableAlertRulesResponseBody} extends {@link TeaModel}
 *
 * <p>DisableAlertRulesResponseBody</p>
 */
public class DisableAlertRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Integer data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DisableAlertRulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableAlertRulesResponseBody create() {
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

        private Builder(DisableAlertRulesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The number of updated rules.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder data(Integer data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7B29AEF3-95F0-571D-A1C6-E31D59BAD3A4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DisableAlertRulesResponseBody build() {
            return new DisableAlertRulesResponseBody(this);
        } 

    } 

}
