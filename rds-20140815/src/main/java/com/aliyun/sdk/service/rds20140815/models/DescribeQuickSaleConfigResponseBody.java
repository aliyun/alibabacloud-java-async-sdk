// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeQuickSaleConfigResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeQuickSaleConfigResponseBody</p>
 */
public class DescribeQuickSaleConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Commodity")
    private String commodity;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.Map<String, ?> items;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeQuickSaleConfigResponseBody(Builder builder) {
        this.commodity = builder.commodity;
        this.items = builder.items;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeQuickSaleConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return commodity
     */
    public String getCommodity() {
        return this.commodity;
    }

    /**
     * @return items
     */
    public java.util.Map<String, ?> getItems() {
        return this.items;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String commodity; 
        private java.util.Map<String, ?> items; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeQuickSaleConfigResponseBody model) {
            this.commodity = model.commodity;
            this.items = model.items;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The commodity code. Valid values:</p>
         * <ul>
         * <li><p>rds: subscription</p>
         * </li>
         * <li><p>bards: pay-as-you-go</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>rds</p>
         */
        public Builder commodity(String commodity) {
            this.commodity = commodity;
            return this;
        }

        /**
         * <p>The commodity configuration details.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou&quot;:{&quot;MySQL&quot;:{&quot;8.0&quot;:{&quot;Basic&quot;:{&quot;cloud_essd0&quot;:[{&quot;engineVersion&quot;:&quot;8.0&quot;,&quot;commodity&quot;:&quot;rds&quot;,&quot;specification&quot;:[{&quot;classBlock&quot;:{&quot;standards&quot;:&quot;General-purpose&quot;,&quot;classCode&quot;:&quot;mysql.n2e.medium.1&quot;,&quot;description&quot;:&quot;2 vCPUs, 4GB RAM&quot;},&quot;storageBlock&quot;:{&quot;min&quot;:&quot;20&quot;,&quot;max&quot;:&quot;30000&quot;,&quot;step&quot;:&quot;5&quot;},&quot;zoneIdList&quot;:&quot;cn-hangzhou-j,cn-hangzhou-e,cn-hangzhou-k&quot;}],&quot;nodeType&quot;:&quot;Basic&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;engine&quot;:&quot;MySQL&quot;,&quot;storageType&quot;:&quot;cloud_essd0&quot;}]}}}}}</p>
         */
        public Builder items(java.util.Map<String, ?> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5DFFE9EC-3369-5937-A4E2-507C0C86A4C6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeQuickSaleConfigResponseBody build() {
            return new DescribeQuickSaleConfigResponseBody(this);
        } 

    } 

}
