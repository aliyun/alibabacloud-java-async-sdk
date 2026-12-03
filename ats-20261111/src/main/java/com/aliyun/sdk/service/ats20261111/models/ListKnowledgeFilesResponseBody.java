// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link ListKnowledgeFilesResponseBody} extends {@link TeaModel}
 *
 * <p>ListKnowledgeFilesResponseBody</p>
 */
public class ListKnowledgeFilesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListKnowledgeFilesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListKnowledgeFilesResponseBody create() {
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

        private Builder(ListKnowledgeFilesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>请求的唯一标识，可用于定位本次调用。</p>
         * 
         * <strong>example:</strong>
         * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListKnowledgeFilesResponseBody build() {
            return new ListKnowledgeFilesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListKnowledgeFilesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeFilesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Digest")
        private String digest;

        @com.aliyun.core.annotation.NameInMap("FileId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String knowledgeBaseId;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("ParseStatus")
        private String parseStatus;

        @com.aliyun.core.annotation.NameInMap("RelativePath")
        @com.aliyun.core.annotation.Validation(required = true)
        private String relativePath;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long sizeBytes;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        private Items(Builder builder) {
            this.digest = builder.digest;
            this.fileId = builder.fileId;
            this.knowledgeBaseId = builder.knowledgeBaseId;
            this.name = builder.name;
            this.parseStatus = builder.parseStatus;
            this.relativePath = builder.relativePath;
            this.sizeBytes = builder.sizeBytes;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return knowledgeBaseId
         */
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return parseStatus
         */
        public String getParseStatus() {
            return this.parseStatus;
        }

        /**
         * @return relativePath
         */
        public String getRelativePath() {
            return this.relativePath;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String digest; 
            private String fileId; 
            private String knowledgeBaseId; 
            private String name; 
            private String parseStatus; 
            private String relativePath; 
            private Long sizeBytes; 
            private String status; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.digest = model.digest;
                this.fileId = model.fileId;
                this.knowledgeBaseId = model.knowledgeBaseId;
                this.name = model.name;
                this.parseStatus = model.parseStatus;
                this.relativePath = model.relativePath;
                this.sizeBytes = model.sizeBytes;
                this.status = model.status;
            } 

            /**
             * <p>引用内容的摘要，用于核对所引用的版本。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>文件 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>知识库 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
             */
            public Builder knowledgeBaseId(String knowledgeBaseId) {
                this.knowledgeBaseId = knowledgeBaseId;
                return this;
            }

            /**
             * <p>名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>登录回归</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>上传文件解析任务的状态。</p>
             * 
             * <strong>example:</strong>
             * <p>processing</p>
             */
            public Builder parseStatus(String parseStatus) {
                this.parseStatus = parseStatus;
                return this;
            }

            /**
             * <p>相对路径。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>regression/login.md</p>
             */
            public Builder relativePath(String relativePath) {
                this.relativePath = relativePath;
                return this;
            }

            /**
             * <p>内容大小，单位为字节。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            /**
             * <p>当前资源或操作的处理状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeFilesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeFilesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HasMore")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("Items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.hasMore = builder.hasMore;
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return maxResults
         */
        public Integer getMaxResults() {
            return this.maxResults;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        public static final class Builder {
            private Boolean hasMore; 
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.hasMore = model.hasMore;
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
             * <p>This parameter is required.</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>本页查询返回的记录列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>单页最多返回的记录数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>分页令牌。继续查询时沿用上一页返回的值，并保持筛选条件一致。</p>
             * 
             * <strong>example:</strong>
             * <p>eyJwYWdlIjoyfQ</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
