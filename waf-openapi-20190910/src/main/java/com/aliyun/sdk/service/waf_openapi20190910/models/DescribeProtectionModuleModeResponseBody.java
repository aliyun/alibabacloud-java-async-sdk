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
 * {@link DescribeProtectionModuleModeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProtectionModuleModeResponseBody</p>
 */
public class DescribeProtectionModuleModeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Mode")
    private Integer mode;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeProtectionModuleModeResponseBody(Builder builder) {
        this.mode = builder.mode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionModuleModeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mode
     */
    public Integer getMode() {
        return this.mode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer mode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeProtectionModuleModeResponseBody model) {
            this.mode = model.mode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The current protection pattern used by the protection module. The valid values and meanings of this parameter vary based on the <strong>DefenseType</strong> request parameter.</p>
         * <ul>
         * <li><p>If <strong>DefenseType</strong> is set to <strong>waf</strong> (the rule protection engine), valid values of <strong>Mode</strong>:</p>
         * <ul>
         * <li><strong>0</strong>: Block Mode.</li>
         * <li><strong>1</strong>: alert mode.</li>
         * </ul>
         * </li>
         * <li><p>If <strong>DefenseType</strong> is set to <strong>dld</strong> (the deep learning engine), valid values of <strong>Mode</strong>:</p>
         * <ul>
         * <li><strong>0</strong>: alert mode.</li>
         * <li><strong>1</strong>: Block Mode.</li>
         * </ul>
         * </li>
         * <li><p>If <strong>DefenseType</strong> is set to <strong>ac_cc</strong> (HTTP flood protection), valid values of <strong>Mode</strong>:</p>
         * <ul>
         * <li><strong>0</strong>: protection mode.</li>
         * <li><strong>1</strong>: protection-emergency mode.</li>
         * </ul>
         * </li>
         * <li><p>If <strong>DefenseType</strong> is set to <strong>antifraud</strong> (data risk control), valid values of <strong>Mode</strong>:</p>
         * <ul>
         * <li><strong>0</strong>: alert mode.</li>
         * <li><strong>1</strong>: Block Mode.</li>
         * <li><strong>2</strong>: strict Block Mode.</li>
         * </ul>
         * </li>
         * <li><p>If <strong>DefenseType</strong> is set to <strong>normalized</strong> (proactive defense), valid values of <strong>Mode</strong>:</p>
         * <ul>
         * <li><strong>0</strong>: alert mode.</li>
         * <li><strong>1</strong>: Block Mode.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder mode(Integer mode) {
            this.mode = mode;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>DE14845A-F46F-59BE-B8F7-6ED7A787D213</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeProtectionModuleModeResponseBody build() {
            return new DescribeProtectionModuleModeResponseBody(this);
        } 

    } 

}
