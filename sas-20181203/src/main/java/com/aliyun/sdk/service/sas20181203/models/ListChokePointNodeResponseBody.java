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
 * {@link ListChokePointNodeResponseBody} extends {@link TeaModel}
 *
 * <p>ListChokePointNodeResponseBody</p>
 */
public class ListChokePointNodeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ChokePointNodeList")
    private java.util.List<ChokePointNodeList> chokePointNodeList;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListChokePointNodeResponseBody(Builder builder) {
        this.chokePointNodeList = builder.chokePointNodeList;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListChokePointNodeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return chokePointNodeList
     */
    public java.util.List<ChokePointNodeList> getChokePointNodeList() {
        return this.chokePointNodeList;
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<ChokePointNodeList> chokePointNodeList; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListChokePointNodeResponseBody model) {
            this.chokePointNodeList = model.chokePointNodeList;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of choke points.</p>
         */
        public Builder chokePointNodeList(java.util.List<ChokePointNodeList> chokePointNodeList) {
            this.chokePointNodeList = chokePointNodeList;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListChokePointNodeResponseBody build() {
            return new ListChokePointNodeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListChokePointNodeResponseBody} extends {@link TeaModel}
     *
     * <p>ListChokePointNodeResponseBody</p>
     */
    public static class ChokePointNodeList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NodeDetail")
        private String nodeDetail;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("NodeUuid")
        private String nodeUuid;

        @com.aliyun.core.annotation.NameInMap("SensitiveAssetCount")
        private Integer sensitiveAssetCount;

        @com.aliyun.core.annotation.NameInMap("ThroughPathCount")
        private Integer throughPathCount;

        private ChokePointNodeList(Builder builder) {
            this.nodeDetail = builder.nodeDetail;
            this.nodeName = builder.nodeName;
            this.nodeType = builder.nodeType;
            this.nodeUuid = builder.nodeUuid;
            this.sensitiveAssetCount = builder.sensitiveAssetCount;
            this.throughPathCount = builder.throughPathCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChokePointNodeList create() {
            return builder().build();
        }

        /**
         * @return nodeDetail
         */
        public String getNodeDetail() {
            return this.nodeDetail;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return nodeUuid
         */
        public String getNodeUuid() {
            return this.nodeUuid;
        }

        /**
         * @return sensitiveAssetCount
         */
        public Integer getSensitiveAssetCount() {
            return this.sensitiveAssetCount;
        }

        /**
         * @return throughPathCount
         */
        public Integer getThroughPathCount() {
            return this.throughPathCount;
        }

        public static final class Builder {
            private String nodeDetail; 
            private String nodeName; 
            private String nodeType; 
            private String nodeUuid; 
            private Integer sensitiveAssetCount; 
            private Integer throughPathCount; 

            private Builder() {
            } 

            private Builder(ChokePointNodeList model) {
                this.nodeDetail = model.nodeDetail;
                this.nodeName = model.nodeName;
                this.nodeType = model.nodeType;
                this.nodeUuid = model.nodeUuid;
                this.sensitiveAssetCount = model.sensitiveAssetCount;
                this.throughPathCount = model.throughPathCount;
            } 

            /**
             * <p>The details of the node. The value is a JSON string, and the content varies based on the node type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;key&quot;:&quot;value&quot;}</p>
             */
            public Builder nodeDetail(String nodeDetail) {
                this.nodeDetail = nodeDetail;
                return this;
            }

            /**
             * <p>The name of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>admin-role</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The node type. Valid values: role, user_group, access_key, host, bucket, mag, and credential. The actual values are subject to the server configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>host</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>The UUID of the choke point.</p>
             * 
             * <strong>example:</strong>
             * <p>cp-8vb3a9f2d1e0****</p>
             */
            public Builder nodeUuid(String nodeUuid) {
                this.nodeUuid = nodeUuid;
                return this;
            }

            /**
             * <p>The number of sensitive assets associated with the node.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder sensitiveAssetCount(Integer sensitiveAssetCount) {
                this.sensitiveAssetCount = sensitiveAssetCount;
                return this;
            }

            /**
             * <p>The number of attack paths that pass through the node.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder throughPathCount(Integer throughPathCount) {
                this.throughPathCount = throughPathCount;
                return this;
            }

            public ChokePointNodeList build() {
                return new ChokePointNodeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListChokePointNodeResponseBody} extends {@link TeaModel}
     *
     * <p>ListChokePointNodeResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of entries on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The number of entries returned per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
}
