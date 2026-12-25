// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ListExtensionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListExtensionsResponseBody</p>
 */
public class ListExtensionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PagingInfo")
    private PagingInfo pagingInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListExtensionsResponseBody(Builder builder) {
        this.pagingInfo = builder.pagingInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListExtensionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pagingInfo
     */
    public PagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private PagingInfo pagingInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListExtensionsResponseBody model) {
            this.pagingInfo = model.pagingInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The paginated results of custom extensions.</p>
         */
        public Builder pagingInfo(PagingInfo pagingInfo) {
            this.pagingInfo = pagingInfo;
            return this;
        }

        /**
         * <p>The unique identifier of the request. Provide this value when you troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE821</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListExtensionsResponseBody build() {
            return new ListExtensionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListExtensionsResponseBody</p>
     */
    public static class BindEventList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventCode")
        private String eventCode;

        @com.aliyun.core.annotation.NameInMap("EventName")
        private String eventName;

        private BindEventList(Builder builder) {
            this.eventCode = builder.eventCode;
            this.eventName = builder.eventName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindEventList create() {
            return builder().build();
        }

        /**
         * @return eventCode
         */
        public String getEventCode() {
            return this.eventCode;
        }

        /**
         * @return eventName
         */
        public String getEventName() {
            return this.eventName;
        }

        public static final class Builder {
            private String eventCode; 
            private String eventName; 

            private Builder() {
            } 

            private Builder(BindEventList model) {
                this.eventCode = model.eventCode;
                this.eventName = model.eventName;
            } 

            /**
             * <p>The code of the extension point event. You can use this value as the EventCode parameter for ListEnabledExtensionsForProject.</p>
             * 
             * <strong>example:</strong>
             * <p>commit-file</p>
             */
            public Builder eventCode(String eventCode) {
                this.eventCode = eventCode;
                return this;
            }

            /**
             * <p>The name of the extension point event.</p>
             * 
             * <strong>example:</strong>
             * <p>Pre-submission event for a file</p>
             */
            public Builder eventName(String eventName) {
                this.eventName = eventName;
                return this;
            }

            public BindEventList build() {
                return new BindEventList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListExtensionsResponseBody</p>
     */
    public static class Extensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BindEventList")
        private java.util.List<BindEventList> bindEventList;

        @com.aliyun.core.annotation.NameInMap("ExtensionCode")
        private String extensionCode;

        @com.aliyun.core.annotation.NameInMap("ExtensionDesc")
        private String extensionDesc;

        @com.aliyun.core.annotation.NameInMap("ExtensionName")
        private String extensionName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private Extensions(Builder builder) {
            this.bindEventList = builder.bindEventList;
            this.extensionCode = builder.extensionCode;
            this.extensionDesc = builder.extensionDesc;
            this.extensionName = builder.extensionName;
            this.owner = builder.owner;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extensions create() {
            return builder().build();
        }

        /**
         * @return bindEventList
         */
        public java.util.List<BindEventList> getBindEventList() {
            return this.bindEventList;
        }

        /**
         * @return extensionCode
         */
        public String getExtensionCode() {
            return this.extensionCode;
        }

        /**
         * @return extensionDesc
         */
        public String getExtensionDesc() {
            return this.extensionDesc;
        }

        /**
         * @return extensionName
         */
        public String getExtensionName() {
            return this.extensionName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        public static final class Builder {
            private java.util.List<BindEventList> bindEventList; 
            private String extensionCode; 
            private String extensionDesc; 
            private String extensionName; 
            private String owner; 
            private Integer status; 

            private Builder() {
            } 

            private Builder(Extensions model) {
                this.bindEventList = model.bindEventList;
                this.extensionCode = model.extensionCode;
                this.extensionDesc = model.extensionDesc;
                this.extensionName = model.extensionName;
                this.owner = model.owner;
                this.status = model.status;
            } 

            /**
             * <p>The list of extension point events bound to the extension.</p>
             */
            public Builder bindEventList(java.util.List<BindEventList> bindEventList) {
                this.bindEventList = bindEventList;
                return this;
            }

            /**
             * <p>The unique code of the extension. You can use this code to query details or enable and disable the extension in a workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>a12bc3456789426e9f013ab456789def</p>
             */
            public Builder extensionCode(String extensionCode) {
                this.extensionCode = extensionCode;
                return this;
            }

            /**
             * <p>The description of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>Check whether the code meets team specifications before submitting an SQL file</p>
             */
            public Builder extensionDesc(String extensionDesc) {
                this.extensionDesc = extensionDesc;
                return this;
            }

            /**
             * <p>The name of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>SQL submission specification check</p>
             */
            public Builder extensionName(String extensionName) {
                this.extensionName = extensionName;
                return this;
            }

            /**
             * <p>The user ID of the extension owner.</p>
             * 
             * <strong>example:</strong>
             * <p>21323672****5500</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The status of the extension. Valid values:</p>
             * <ul>
             * <li>0: testing.</li>
             * <li>1: online.</li>
             * <li>2: disabled.</li>
             * <li>3: invalid.</li>
             * <li>4: pending approval.</li>
             * <li>5: approved.</li>
             * <li>6: rejected.
             * To check whether the extension is enabled in a workspace, call the ListEnabledExtensionsForProject operation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public Extensions build() {
                return new Extensions(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListExtensionsResponseBody</p>
     */
    public static class PagingInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Extensions")
        private java.util.List<Extensions> extensions;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PagingInfo(Builder builder) {
            this.extensions = builder.extensions;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PagingInfo create() {
            return builder().build();
        }

        /**
         * @return extensions
         */
        public java.util.List<Extensions> getExtensions() {
            return this.extensions;
        }

        /**
         * @return pageNumber
         */
        public Integer getPageNumber() {
            return this.pageNumber;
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
            private java.util.List<Extensions> extensions; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PagingInfo model) {
                this.extensions = model.extensions;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of custom extensions on the current page. An empty array is returned if the page number exceeds the total number of pages.</p>
             */
            public Builder extensions(java.util.List<Extensions> extensions) {
                this.extensions = extensions;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Integer pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The maximum number of records returned per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of custom extensions that meet the query conditions across all pages.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PagingInfo build() {
                return new PagingInfo(this);
            } 

        } 

    }
}
