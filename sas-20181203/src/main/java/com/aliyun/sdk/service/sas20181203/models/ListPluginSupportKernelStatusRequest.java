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
 * {@link ListPluginSupportKernelStatusRequest} extends {@link RequestModel}
 *
 * <p>ListPluginSupportKernelStatusRequest</p>
 */
public class ListPluginSupportKernelStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Kernel")
    private String kernel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Os")
    private String os;

    private ListPluginSupportKernelStatusRequest(Builder builder) {
        super(builder);
        this.kernel = builder.kernel;
        this.os = builder.os;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPluginSupportKernelStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return kernel
     */
    public String getKernel() {
        return this.kernel;
    }

    /**
     * @return os
     */
    public String getOs() {
        return this.os;
    }

    public static final class Builder extends Request.Builder<ListPluginSupportKernelStatusRequest, Builder> {
        private String kernel; 
        private String os; 

        private Builder() {
            super();
        } 

        private Builder(ListPluginSupportKernelStatusRequest request) {
            super(request);
            this.kernel = request.kernel;
            this.os = request.os;
        } 

        /**
         * <p>The kernel version of the operating system.</p>
         * 
         * <strong>example:</strong>
         * <p>4.18.0-553.34.1.el8_10.x86_64</p>
         */
        public Builder kernel(String kernel) {
            this.putQueryParameter("Kernel", kernel);
            this.kernel = kernel;
            return this;
        }

        /**
         * <p>The operating system.</p>
         * 
         * <strong>example:</strong>
         * <p>rocky_linux</p>
         */
        public Builder os(String os) {
            this.putQueryParameter("Os", os);
            this.os = os;
            return this;
        }

        @Override
        public ListPluginSupportKernelStatusRequest build() {
            return new ListPluginSupportKernelStatusRequest(this);
        } 

    } 

}
