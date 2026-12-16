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
 * {@link ListAttackSurfacePathEventResponseBody} extends {@link TeaModel}
 *
 * <p>ListAttackSurfacePathEventResponseBody</p>
 */
public class ListAttackSurfacePathEventResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AttackSurfacePathEventList")
    private java.util.List<AttackSurfacePathEventList> attackSurfacePathEventList;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAttackSurfacePathEventResponseBody(Builder builder) {
        this.attackSurfacePathEventList = builder.attackSurfacePathEventList;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAttackSurfacePathEventResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attackSurfacePathEventList
     */
    public java.util.List<AttackSurfacePathEventList> getAttackSurfacePathEventList() {
        return this.attackSurfacePathEventList;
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
        private java.util.List<AttackSurfacePathEventList> attackSurfacePathEventList; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAttackSurfacePathEventResponseBody model) {
            this.attackSurfacePathEventList = model.attackSurfacePathEventList;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of attack surface path events. Each item corresponds to an attack path that ends at the specified asset.</p>
         */
        public Builder attackSurfacePathEventList(java.util.List<AttackSurfacePathEventList> attackSurfacePathEventList) {
            this.attackSurfacePathEventList = attackSurfacePathEventList;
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
         * <p>3956048F-9D73-5EDB-834B-4827BB48****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAttackSurfacePathEventResponseBody build() {
            return new ListAttackSurfacePathEventResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAttackSurfacePathEventResponseBody} extends {@link TeaModel}
     *
     * <p>ListAttackSurfacePathEventResponseBody</p>
     */
    public static class AttackSurfacePathEventList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventId")
        private Long eventId;

        @com.aliyun.core.annotation.NameInMap("LastTime")
        private Long lastTime;

        @com.aliyun.core.annotation.NameInMap("PathLength")
        private Integer pathLength;

        @com.aliyun.core.annotation.NameInMap("PathNameDesc")
        private String pathNameDesc;

        @com.aliyun.core.annotation.NameInMap("PathType")
        private java.util.List<String> pathType;

        @com.aliyun.core.annotation.NameInMap("PathTypeDesc")
        private java.util.List<String> pathTypeDesc;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private String riskLevel;

        @com.aliyun.core.annotation.NameInMap("RiskNodeCount")
        private Integer riskNodeCount;

        @com.aliyun.core.annotation.NameInMap("SecurityScore")
        private Float securityScore;

        private AttackSurfacePathEventList(Builder builder) {
            this.eventId = builder.eventId;
            this.lastTime = builder.lastTime;
            this.pathLength = builder.pathLength;
            this.pathNameDesc = builder.pathNameDesc;
            this.pathType = builder.pathType;
            this.pathTypeDesc = builder.pathTypeDesc;
            this.riskLevel = builder.riskLevel;
            this.riskNodeCount = builder.riskNodeCount;
            this.securityScore = builder.securityScore;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttackSurfacePathEventList create() {
            return builder().build();
        }

        /**
         * @return eventId
         */
        public Long getEventId() {
            return this.eventId;
        }

        /**
         * @return lastTime
         */
        public Long getLastTime() {
            return this.lastTime;
        }

        /**
         * @return pathLength
         */
        public Integer getPathLength() {
            return this.pathLength;
        }

        /**
         * @return pathNameDesc
         */
        public String getPathNameDesc() {
            return this.pathNameDesc;
        }

        /**
         * @return pathType
         */
        public java.util.List<String> getPathType() {
            return this.pathType;
        }

        /**
         * @return pathTypeDesc
         */
        public java.util.List<String> getPathTypeDesc() {
            return this.pathTypeDesc;
        }

        /**
         * @return riskLevel
         */
        public String getRiskLevel() {
            return this.riskLevel;
        }

        /**
         * @return riskNodeCount
         */
        public Integer getRiskNodeCount() {
            return this.riskNodeCount;
        }

        /**
         * @return securityScore
         */
        public Float getSecurityScore() {
            return this.securityScore;
        }

        public static final class Builder {
            private Long eventId; 
            private Long lastTime; 
            private Integer pathLength; 
            private String pathNameDesc; 
            private java.util.List<String> pathType; 
            private java.util.List<String> pathTypeDesc; 
            private String riskLevel; 
            private Integer riskNodeCount; 
            private Float securityScore; 

            private Builder() {
            } 

            private Builder(AttackSurfacePathEventList model) {
                this.eventId = model.eventId;
                this.lastTime = model.lastTime;
                this.pathLength = model.pathLength;
                this.pathNameDesc = model.pathNameDesc;
                this.pathType = model.pathType;
                this.pathTypeDesc = model.pathTypeDesc;
                this.riskLevel = model.riskLevel;
                this.riskNodeCount = model.riskNodeCount;
                this.securityScore = model.securityScore;
            } 

            /**
             * <p>The ID of the path event.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder eventId(Long eventId) {
                this.eventId = eventId;
                return this;
            }

            /**
             * <p>The time when the path was last discovered. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1742869699000</p>
             */
            public Builder lastTime(Long lastTime) {
                this.lastTime = lastTime;
                return this;
            }

            /**
             * <p>The length of the path, which is the number of nodes included in the path.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder pathLength(Integer pathLength) {
                this.pathLength = pathLength;
                return this;
            }

            /**
             * <p>The path name description. The readable text is returned in the language specified by Lang.</p>
             * 
             * <strong>example:</strong>
             * <p>Internet Exposure attack path to expose</p>
             */
            public Builder pathNameDesc(String pathNameDesc) {
                this.pathNameDesc = pathNameDesc;
                return this;
            }

            /**
             * <p>The list of path type tags, which indicates the combination of attack techniques used in the path.</p>
             */
            public Builder pathType(java.util.List<String> pathType) {
                this.pathType = pathType;
                return this;
            }

            /**
             * <p>The list of path type descriptions, which corresponds to PathType one by one. The readable text is returned in the language specified by Lang.</p>
             */
            public Builder pathTypeDesc(java.util.List<String> pathTypeDesc) {
                this.pathTypeDesc = pathTypeDesc;
                return this;
            }

            /**
             * <p>The risk level of the path. Valid values:</p>
             * <ul>
             * <li><strong>high</strong>: High risk. The score is not lower than the high-risk threshold, which is 80 by default.</li>
             * <li><strong>medium</strong>: Medium risk. The score is not lower than the medium-risk threshold, which is 50 by default.</li>
             * <li><strong>low</strong>: Low risk. The score is lower than the medium-risk threshold.
             * The thresholds are configurable on the server side.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            /**
             * <p>The total number of risks on the path, which is the sum of the number of risks at each node on the path.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskNodeCount(Integer riskNodeCount) {
                this.riskNodeCount = riskNodeCount;
                return this;
            }

            /**
             * <p>The security score of the path. A higher score indicates a higher risk. The score is calculated based on the weighted sum of the number of risk nodes, the number of sensitive assets, and the path length. The maximum score is 10, and the score is rounded to two decimal places. The weights are configurable on the server side. The risk level is determined by comparing this score with thresholds.</p>
             * 
             * <strong>example:</strong>
             * <p>6.72</p>
             */
            public Builder securityScore(Float securityScore) {
                this.securityScore = securityScore;
                return this;
            }

            public AttackSurfacePathEventList build() {
                return new AttackSurfacePathEventList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAttackSurfacePathEventResponseBody} extends {@link TeaModel}
     *
     * <p>ListAttackSurfacePathEventResponseBody</p>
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
             * <p>The number of entries displayed on the current page during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The page number of the current page displayed during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The number of entries returned per page. Default value: 10.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of attack paths that end at the specified asset and meet the filter conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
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
