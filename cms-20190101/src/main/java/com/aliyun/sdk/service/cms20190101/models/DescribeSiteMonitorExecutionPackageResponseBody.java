// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeSiteMonitorExecutionPackageResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSiteMonitorExecutionPackageResponseBody</p>
 */
public class DescribeSiteMonitorExecutionPackageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeSiteMonitorExecutionPackageResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSiteMonitorExecutionPackageResponseBody create() {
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeSiteMonitorExecutionPackageResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The data returned for the packet capture query, which includes a list of download links for the packet capture files.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request, which is used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A701C2B3-945D-472A-93CB-5EF617D890AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the API request was processed successfully. A value of true indicates success, and a value of false indicates failure. The download links for the packet capture files are returned in Data.Urls.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeSiteMonitorExecutionPackageResponseBody build() {
            return new DescribeSiteMonitorExecutionPackageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSiteMonitorExecutionPackageResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSiteMonitorExecutionPackageResponseBody</p>
     */
    public static class Urls extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private Urls(Builder builder) {
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Urls create() {
            return builder().build();
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String url; 

            private Builder() {
            } 

            private Builder(Urls model) {
                this.url = model.url;
            } 

            /**
             * <p>The download link for the packet capture file.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://packet-download.docs.example.com/site-monitor/execution.pcap">https://packet-download.docs.example.com/site-monitor/execution.pcap</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Urls build() {
                return new Urls(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSiteMonitorExecutionPackageResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSiteMonitorExecutionPackageResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Urls")
        private java.util.List<Urls> urls;

        private Data(Builder builder) {
            this.urls = builder.urls;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return urls
         */
        public java.util.List<Urls> getUrls() {
            return this.urls;
        }

        public static final class Builder {
            private java.util.List<Urls> urls; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.urls = model.urls;
            } 

            /**
             * <p>The list of download links for the packet capture files.</p>
             */
            public Builder urls(java.util.List<Urls> urls) {
                this.urls = urls;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
