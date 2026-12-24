// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mhub20170825.models;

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
 * {@link DescribeDashboardResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDashboardResponseBody</p>
 */
public class DescribeDashboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDashboardResponseBody(Builder builder) {
        this.model = builder.model;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDashboardResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String model; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDashboardResponseBody model) {
            this.model = model.model;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;success&quot;:true,
         *     &quot;model&quot;:{
         *         &quot;perfMonthCount&quot;:0,
         *         &quot;compatibilityMonthCount&quot;:0,
         *         &quot;perfLastMonthCount&quot;:0,
         *         &quot;compatibilityLastMonthCount&quot;:0,
         *         &quot;automationMonthCount&quot;:0,
         *         &quot;automationLastMonthCount&quot;:0
         *     }
         * }</p>
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>4CC30A8F-787C-55CA-87A6-7D1BED56067E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDashboardResponseBody build() {
            return new DescribeDashboardResponseBody(this);
        } 

    } 

}
