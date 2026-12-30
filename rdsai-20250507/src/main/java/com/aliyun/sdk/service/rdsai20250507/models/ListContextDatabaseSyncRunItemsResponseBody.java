// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link ListContextDatabaseSyncRunItemsResponseBody} extends {@link TeaModel}
 *
 * <p>ListContextDatabaseSyncRunItemsResponseBody</p>
 */
public class ListContextDatabaseSyncRunItemsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Long httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListContextDatabaseSyncRunItemsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListContextDatabaseSyncRunItemsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String code; 
        private Data data; 
        private Long httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListContextDatabaseSyncRunItemsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>Example value</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder httpStatusCode(Long httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>Example value</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>id-001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListContextDatabaseSyncRunItemsResponseBody build() {
            return new ListContextDatabaseSyncRunItemsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListContextDatabaseSyncRunItemsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncRunItemsResponseBody</p>
     */
    public static class NodeResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DisplayNameConflict")
        private Boolean displayNameConflict;

        @com.aliyun.core.annotation.NameInMap("ParentConflict")
        private Boolean parentConflict;

        @com.aliyun.core.annotation.NameInMap("TargetNodeId")
        private String targetNodeId;

        @com.aliyun.core.annotation.NameInMap("TargetNodeType")
        private String targetNodeType;

        private NodeResult(Builder builder) {
            this.displayNameConflict = builder.displayNameConflict;
            this.parentConflict = builder.parentConflict;
            this.targetNodeId = builder.targetNodeId;
            this.targetNodeType = builder.targetNodeType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeResult create() {
            return builder().build();
        }

        /**
         * @return displayNameConflict
         */
        public Boolean getDisplayNameConflict() {
            return this.displayNameConflict;
        }

        /**
         * @return parentConflict
         */
        public Boolean getParentConflict() {
            return this.parentConflict;
        }

        /**
         * @return targetNodeId
         */
        public String getTargetNodeId() {
            return this.targetNodeId;
        }

        /**
         * @return targetNodeType
         */
        public String getTargetNodeType() {
            return this.targetNodeType;
        }

        public static final class Builder {
            private Boolean displayNameConflict; 
            private Boolean parentConflict; 
            private String targetNodeId; 
            private String targetNodeType; 

            private Builder() {
            } 

            private Builder(NodeResult model) {
                this.displayNameConflict = model.displayNameConflict;
                this.parentConflict = model.parentConflict;
                this.targetNodeId = model.targetNodeId;
                this.targetNodeType = model.targetNodeType;
            } 

            /**
             * <p>Indicates whether the destination node name is inconsistent with the source and is retained. A value of true indicates that the user has modified the name and this run does not overwrite it.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder displayNameConflict(Boolean displayNameConflict) {
                this.displayNameConflict = displayNameConflict;
                return this;
            }

            /**
             * <p>Indicates whether the destination node location is inconsistent with the source and is retained. A value of true indicates that the user has moved the parent directory of the node and this run does not overwrite it.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder parentConflict(Boolean parentConflict) {
                this.parentConflict = parentConflict;
                return this;
            }

            /**
             * <p>The ID of the corresponding node, such as a folder or document, in the destination knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>ad8c944a-d286-48f1-a6c1-f1693371c0bb</p>
             */
            public Builder targetNodeId(String targetNodeId) {
                this.targetNodeId = targetNodeId;
                return this;
            }

            /**
             * <p>The destination node type. A value of FOLDER indicates a folder, and FILE indicates a document. This field is returned only when the write operation on the destination side is confirmed.</p>
             * 
             * <strong>example:</strong>
             * <p>FOLDER</p>
             */
            public Builder targetNodeType(String targetNodeType) {
                this.targetNodeType = targetNodeType;
                return this;
            }

            public NodeResult build() {
                return new NodeResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListContextDatabaseSyncRunItemsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncRunItemsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArtifactIndex")
        private Integer artifactIndex;

        @com.aliyun.core.annotation.NameInMap("CtxdbDocumentId")
        private String ctxdbDocumentId;

        @com.aliyun.core.annotation.NameInMap("Decision")
        private String decision;

        @com.aliyun.core.annotation.NameInMap("DecisionCategory")
        private String decisionCategory;

        @com.aliyun.core.annotation.NameInMap("ItemKind")
        private String itemKind;

        @com.aliyun.core.annotation.NameInMap("LinkHop")
        private Integer linkHop;

        @com.aliyun.core.annotation.NameInMap("LinkParentProviderDocumentId")
        private String linkParentProviderDocumentId;

        @com.aliyun.core.annotation.NameInMap("NodeItemKey")
        private String nodeItemKey;

        @com.aliyun.core.annotation.NameInMap("NodeResult")
        private NodeResult nodeResult;

        @com.aliyun.core.annotation.NameInMap("ProviderDocumentId")
        private String providerDocumentId;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        private Long sizeBytes;

        @com.aliyun.core.annotation.NameInMap("SourcePath")
        private String sourcePath;

        @com.aliyun.core.annotation.NameInMap("SourceRecordId")
        private String sourceRecordId;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("WriteState")
        private String writeState;

        private Items(Builder builder) {
            this.artifactIndex = builder.artifactIndex;
            this.ctxdbDocumentId = builder.ctxdbDocumentId;
            this.decision = builder.decision;
            this.decisionCategory = builder.decisionCategory;
            this.itemKind = builder.itemKind;
            this.linkHop = builder.linkHop;
            this.linkParentProviderDocumentId = builder.linkParentProviderDocumentId;
            this.nodeItemKey = builder.nodeItemKey;
            this.nodeResult = builder.nodeResult;
            this.providerDocumentId = builder.providerDocumentId;
            this.reason = builder.reason;
            this.sizeBytes = builder.sizeBytes;
            this.sourcePath = builder.sourcePath;
            this.sourceRecordId = builder.sourceRecordId;
            this.title = builder.title;
            this.updatedAt = builder.updatedAt;
            this.writeState = builder.writeState;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return artifactIndex
         */
        public Integer getArtifactIndex() {
            return this.artifactIndex;
        }

        /**
         * @return ctxdbDocumentId
         */
        public String getCtxdbDocumentId() {
            return this.ctxdbDocumentId;
        }

        /**
         * @return decision
         */
        public String getDecision() {
            return this.decision;
        }

        /**
         * @return decisionCategory
         */
        public String getDecisionCategory() {
            return this.decisionCategory;
        }

        /**
         * @return itemKind
         */
        public String getItemKind() {
            return this.itemKind;
        }

        /**
         * @return linkHop
         */
        public Integer getLinkHop() {
            return this.linkHop;
        }

        /**
         * @return linkParentProviderDocumentId
         */
        public String getLinkParentProviderDocumentId() {
            return this.linkParentProviderDocumentId;
        }

        /**
         * @return nodeItemKey
         */
        public String getNodeItemKey() {
            return this.nodeItemKey;
        }

        /**
         * @return nodeResult
         */
        public NodeResult getNodeResult() {
            return this.nodeResult;
        }

        /**
         * @return providerDocumentId
         */
        public String getProviderDocumentId() {
            return this.providerDocumentId;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        /**
         * @return sourcePath
         */
        public String getSourcePath() {
            return this.sourcePath;
        }

        /**
         * @return sourceRecordId
         */
        public String getSourceRecordId() {
            return this.sourceRecordId;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return writeState
         */
        public String getWriteState() {
            return this.writeState;
        }

        public static final class Builder {
            private Integer artifactIndex; 
            private String ctxdbDocumentId; 
            private String decision; 
            private String decisionCategory; 
            private String itemKind; 
            private Integer linkHop; 
            private String linkParentProviderDocumentId; 
            private String nodeItemKey; 
            private NodeResult nodeResult; 
            private String providerDocumentId; 
            private String reason; 
            private Long sizeBytes; 
            private String sourcePath; 
            private String sourceRecordId; 
            private String title; 
            private String updatedAt; 
            private String writeState; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.artifactIndex = model.artifactIndex;
                this.ctxdbDocumentId = model.ctxdbDocumentId;
                this.decision = model.decision;
                this.decisionCategory = model.decisionCategory;
                this.itemKind = model.itemKind;
                this.linkHop = model.linkHop;
                this.linkParentProviderDocumentId = model.linkParentProviderDocumentId;
                this.nodeItemKey = model.nodeItemKey;
                this.nodeResult = model.nodeResult;
                this.providerDocumentId = model.providerDocumentId;
                this.reason = model.reason;
                this.sizeBytes = model.sizeBytes;
                this.sourcePath = model.sourcePath;
                this.sourceRecordId = model.sourceRecordId;
                this.title = model.title;
                this.updatedAt = model.updatedAt;
                this.writeState = model.writeState;
            } 

            /**
             * <p>The document shard index.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder artifactIndex(Integer artifactIndex) {
                this.artifactIndex = artifactIndex;
                return this;
            }

            /**
             * <p>The ContextDB document ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cd-as1llqmkol****</p>
             */
            public Builder ctxdbDocumentId(String ctxdbDocumentId) {
                this.ctxdbDocumentId = ctxdbDocumentId;
                return this;
            }

            /**
             * <p>The fine-grained execution status of the current synchronization item, which indicates the processing result of a single document in this run. Common valid values include uploaded, uploaded-pending-review, upload-accepted, upload-busy, metadata-updating, metadata-updated, migrated, failed, source-failed, replace, warning, deferred, resume, skip, skipped, unsupported, and cancelled.</p>
             * 
             * <strong>example:</strong>
             * <p>uploaded</p>
             */
            public Builder decision(String decision) {
                this.decision = decision;
                return this;
            }

            /**
             * <p>The aggregated display status of the current synchronization item. Known mappings include success, failure, processing, and skipped. Unknown Decision values are passed through as-is.</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder decisionCategory(String decisionCategory) {
                this.decisionCategory = decisionCategory;
                return this;
            }

            /**
             * <p>The item type. This field is returned only for source directory node items and is fixed to node. This field is not returned for document items.</p>
             * 
             * <strong>example:</strong>
             * <p>node</p>
             */
            public Builder itemKind(String itemKind) {
                this.itemKind = itemKind;
                return this;
            }

            /**
             * <p>The number of link hops, which indicates how many levels of intra-document links the document has passed through from the user-selected scope to be brought into the current synchronization. The value starts from 1, and the upper limit is determined by the linkDepth parameter in the datasource config. If the same document is linked by multiple paths, the minimum number of hops is used. Documents within the user-selected scope, including child documents expanded along the folder, are not brought in by links, and null is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder linkHop(Integer linkHop) {
                this.linkHop = linkHop;
                return this;
            }

            /**
             * <p>The document ID of the source parent document on the source side, which is the previous-hop document that contains the link in its body and brings this document into the current synchronization. This field is returned together with LinkHop. For documents within the user-selected scope, null is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>doc-1234567890</p>
             */
            public Builder linkParentProviderDocumentId(String linkParentProviderDocumentId) {
                this.linkParentProviderDocumentId = linkParentProviderDocumentId;
                return this;
            }

            /**
             * <p>The stable identifier of the source node, which is the SHA-256 digest of the source node key. The identifier remains the same for the same source directory node across multiple runs.</p>
             * 
             * <strong>example:</strong>
             * <p>bd2d3443092793b588b5f9bb5919e787939de4306cc0839cdd04d0cad579e08d</p>
             */
            public Builder nodeItemKey(String nodeItemKey) {
                this.nodeItemKey = nodeItemKey;
                return this;
            }

            /**
             * <p>The synchronization result of the source node. This field is returned only when result fields are available. It is not returned in the pending state.</p>
             */
            public Builder nodeResult(NodeResult nodeResult) {
                this.nodeResult = nodeResult;
                return this;
            }

            /**
             * <p>The source document ID.</p>
             * 
             * <strong>example:</strong>
             * <p>doc-1234567890</p>
             */
            public Builder providerDocumentId(String providerDocumentId) {
                this.providerDocumentId = providerDocumentId;
                return this;
            }

            /**
             * <p>The processing reason or failure reason.</p>
             * 
             * <strong>example:</strong>
             * <p>The data source authorization has expired</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The size in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            /**
             * <p>The source path.</p>
             * 
             * <strong>example:</strong>
             * <p>/R&amp;D documents/Project plan</p>
             */
            public Builder sourcePath(String sourcePath) {
                this.sourcePath = sourcePath;
                return this;
            }

            /**
             * <p>The source record ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sr-as1llqmkol****</p>
             */
            public Builder sourceRecordId(String sourceRecordId) {
                this.sourceRecordId = sourceRecordId;
                return this;
            }

            /**
             * <p>The title.</p>
             * 
             * <strong>example:</strong>
             * <p>Project plan</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:00:00+08:00</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The node write status. A value of pending indicates that the write operation on the destination side is not yet confirmed. A value of settled indicates that a conclusion has been reached in this run.</p>
             * 
             * <strong>example:</strong>
             * <p>settled</p>
             */
            public Builder writeState(String writeState) {
                this.writeState = writeState;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListContextDatabaseSyncRunItemsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncRunItemsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private Data(Builder builder) {
            this.items = builder.items;
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private Integer page; 
            private Integer pageSize; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * <p>The data list.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;SourceRecordId&quot;:&quot;sr-as1llqmkol****&quot;, &quot;ArtifactIndex&quot;:0, &quot;ProviderDocumentId&quot;:&quot;doc-1234567890&quot;, &quot;Title&quot;:&quot;Project plan&quot;}]</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The page number, starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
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
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
