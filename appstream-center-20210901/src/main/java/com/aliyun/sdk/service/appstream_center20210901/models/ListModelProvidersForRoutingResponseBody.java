// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link ListModelProvidersForRoutingResponseBody} extends {@link TeaModel}
 *
 * <p>ListModelProvidersForRoutingResponseBody</p>
 */
public class ListModelProvidersForRoutingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListModelProvidersForRoutingResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListModelProvidersForRoutingResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListModelProvidersForRoutingResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The candidate results of the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProviderList&quot;:[{&quot;ProviderName&quot;:&quot;seedance&quot;,&quot;Name&quot;:&quot;Seedance&quot;,&quot;ProviderType&quot;:&quot;Managed&quot;}]}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID, which uniquely identifies the request.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListModelProvidersForRoutingResponseBody build() {
            return new ListModelProvidersForRoutingResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListModelProvidersForRoutingResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelProvidersForRoutingResponseBody</p>
     */
    public static class ProviderList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ProviderName")
        private String providerName;

        @com.aliyun.core.annotation.NameInMap("ProviderType")
        private String providerType;

        private ProviderList(Builder builder) {
            this.name = builder.name;
            this.providerName = builder.providerName;
            this.providerType = builder.providerType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProviderList create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return providerName
         */
        public String getProviderName() {
            return this.providerName;
        }

        /**
         * @return providerType
         */
        public String getProviderType() {
            return this.providerType;
        }

        public static final class Builder {
            private String name; 
            private String providerName; 
            private String providerType; 

            private Builder() {
            } 

            private Builder(ProviderList model) {
                this.name = model.name;
                this.providerName = model.providerName;
                this.providerType = model.providerType;
            } 

            /**
             * <p>The display name of the provider.</p>
             * 
             * <strong>example:</strong>
             * <p>Seedance</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The provider code used to query candidate models.</p>
             * 
             * <strong>example:</strong>
             * <p>seedance</p>
             */
            public Builder providerName(String providerName) {
                this.providerName = providerName;
                return this;
            }

            /**
             * <p>The type of the provider.</p>
             * 
             * <strong>example:</strong>
             * <p>Managed</p>
             */
            public Builder providerType(String providerType) {
                this.providerType = providerType;
                return this;
            }

            public ProviderList build() {
                return new ProviderList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListModelProvidersForRoutingResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelProvidersForRoutingResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProviderList")
        private java.util.List<ProviderList> providerList;

        private Data(Builder builder) {
            this.providerList = builder.providerList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return providerList
         */
        public java.util.List<ProviderList> getProviderList() {
            return this.providerList;
        }

        public static final class Builder {
            private java.util.List<ProviderList> providerList; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.providerList = model.providerList;
            } 

            /**
             * <p>The additional third-party providers available for the current scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;ProviderName&quot;:&quot;seedance&quot;,&quot;Name&quot;:&quot;Seedance&quot;,&quot;ProviderType&quot;:&quot;Managed&quot;}]</p>
             */
            public Builder providerList(java.util.List<ProviderList> providerList) {
                this.providerList = providerList;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
