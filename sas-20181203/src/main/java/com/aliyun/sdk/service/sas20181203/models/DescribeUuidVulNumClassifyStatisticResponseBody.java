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
 * {@link DescribeUuidVulNumClassifyStatisticResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUuidVulNumClassifyStatisticResponseBody</p>
 */
public class DescribeUuidVulNumClassifyStatisticResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.Map<String, DataValue> data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeUuidVulNumClassifyStatisticResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUuidVulNumClassifyStatisticResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.Map<String, DataValue> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.Map<String, DataValue> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeUuidVulNumClassifyStatisticResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The vulnerability statistics returned based on the unique identifiers of assets. The keys of the map are the server UUIDs or image IDs specified in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;1234567890abcdef1234567890abcdef&quot;:{&quot;CveNum&quot;:1,&quot;EmgNum&quot;:0,&quot;SysNum&quot;:0,&quot;CmsNum&quot;:0,&quot;AppNum&quot;:0,&quot;ScaNum&quot;:2,&quot;VulAsapSum&quot;:1,&quot;VulLaterSum&quot;:1,&quot;VulNntfSum&quot;:1,&quot;SysAsapNum&quot;:1}}</p>
         */
        public Builder data(java.util.Map<String, DataValue> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>FDF7B8D9-8493-4B90-8D13-E0C1FFCE5F97</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeUuidVulNumClassifyStatisticResponseBody build() {
            return new DescribeUuidVulNumClassifyStatisticResponseBody(this);
        } 

    } 

}
