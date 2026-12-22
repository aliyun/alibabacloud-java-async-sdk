// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeProtectionModuleCodeConfigResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProtectionModuleCodeConfigResponseBody</p>
 */
public class DescribeProtectionModuleCodeConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CodeConfigs")
    private String codeConfigs;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeProtectionModuleCodeConfigResponseBody(Builder builder) {
        this.codeConfigs = builder.codeConfigs;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionModuleCodeConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return codeConfigs
     */
    public String getCodeConfigs() {
        return this.codeConfigs;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String codeConfigs; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeProtectionModuleCodeConfigResponseBody model) {
            this.codeConfigs = model.codeConfigs;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The specific configurations of region codes, represented as a string converted from a JSON array. Each element in the JSON array represents a type of region code and contains the following fields:</p>
         * <ul>
         * <li><p><strong>code</strong>: Integer | The type of the region code. Valid values: <strong>0</strong> (region codes for regions inside the Chinese mainland) and <strong>1</strong> (region codes for regions outside the Chinese mainland).</p>
         * </li>
         * <li><p><strong>name</strong>: String | All region codes of this type. Multiple region codes are separated by commas (,). For more information about the specific meanings of region codes, see the descriptions below the <strong>Response parameters</strong> table.</p>
         * </li>
         * <li><p><strong>env</strong>: String | Indicates whether the region code is available. Valid values: <strong>online</strong> (available) and <strong>offline</strong> (unavailable).</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;code&quot;:0,&quot;name&quot;:&quot;310000,530000,150000,110000,TW_01,220000,510000,120000,640000,340000,370000,140000,440000,450000,650000,320000,360000,130000,410000,330000,460000,420000,430000,MO_01,620000,350000,540000,520000,210000,500000,610000,630000,HK_01,230000&quot;,&quot;env&quot;:&quot;online&quot;}]</p>
         */
        public Builder codeConfigs(String codeConfigs) {
            this.codeConfigs = codeConfigs;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>BE3911B8-9D96-5B39-8875-503BBC9DA4BF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeProtectionModuleCodeConfigResponseBody build() {
            return new DescribeProtectionModuleCodeConfigResponseBody(this);
        } 

    } 

}
