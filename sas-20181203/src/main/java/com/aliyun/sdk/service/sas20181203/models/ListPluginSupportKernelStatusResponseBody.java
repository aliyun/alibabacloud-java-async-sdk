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
 * {@link ListPluginSupportKernelStatusResponseBody} extends {@link TeaModel}
 *
 * <p>ListPluginSupportKernelStatusResponseBody</p>
 */
public class ListPluginSupportKernelStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("List")
    private java.util.List<List> list;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListPluginSupportKernelStatusResponseBody(Builder builder) {
        this.list = builder.list;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPluginSupportKernelStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return list
     */
    public java.util.List<List> getList() {
        return this.list;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<List> list; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListPluginSupportKernelStatusResponseBody model) {
            this.list = model.list;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of information about the kernels supported by the plugin.</p>
         */
        public Builder list(java.util.List<List> list) {
            this.list = list;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>F8B6F758-BCD4-597A-8A2C-DA5A552C****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListPluginSupportKernelStatusResponseBody build() {
            return new ListPluginSupportKernelStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPluginSupportKernelStatusResponseBody} extends {@link TeaModel}
     *
     * <p>ListPluginSupportKernelStatusResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PluginName")
        private String pluginName;

        @com.aliyun.core.annotation.NameInMap("Support")
        private Boolean support;

        private List(Builder builder) {
            this.pluginName = builder.pluginName;
            this.support = builder.support;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return pluginName
         */
        public String getPluginName() {
            return this.pluginName;
        }

        /**
         * @return support
         */
        public Boolean getSupport() {
            return this.support;
        }

        public static final class Builder {
            private String pluginName; 
            private Boolean support; 

            private Builder() {
            } 

            private Builder(List model) {
                this.pluginName = model.pluginName;
                this.support = model.support;
            } 

            /**
             * <p>The name of the plugin type. Valid values:</p>
             * <ul>
             * <li><strong>alihips</strong>: Executes the virus and trojan protection feature.</li>
             * <li><strong>alisecguard</strong>: Executes the attack prevention feature.</li>
             * <li><strong>alinet</strong>: Protects servers against network-side attacks.</li>
             * <li><strong>aliwebguard</strong>: Executes the file tamper-proofing feature.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>alihips</p>
             */
            public Builder pluginName(String pluginName) {
                this.pluginName = pluginName;
                return this;
            }

            /**
             * <p>Indicates whether the plugin is supported. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Supported.</li>
             * <li><strong>false</strong>: Not supported.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder support(Boolean support) {
                this.support = support;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
}
