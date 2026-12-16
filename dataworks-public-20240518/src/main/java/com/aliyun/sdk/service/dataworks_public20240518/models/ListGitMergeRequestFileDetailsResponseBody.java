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
 * {@link ListGitMergeRequestFileDetailsResponseBody} extends {@link TeaModel}
 *
 * <p>ListGitMergeRequestFileDetailsResponseBody</p>
 */
public class ListGitMergeRequestFileDetailsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FileDetails")
    private java.util.List<FileDetails> fileDetails;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListGitMergeRequestFileDetailsResponseBody(Builder builder) {
        this.fileDetails = builder.fileDetails;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGitMergeRequestFileDetailsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileDetails
     */
    public java.util.List<FileDetails> getFileDetails() {
        return this.fileDetails;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<FileDetails> fileDetails; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListGitMergeRequestFileDetailsResponseBody model) {
            this.fileDetails = model.fileDetails;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the source and target files. The order is the same as that of the input parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder fileDetails(java.util.List<FileDetails> fileDetails) {
            this.fileDetails = fileDetails;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListGitMergeRequestFileDetailsResponseBody build() {
            return new ListGitMergeRequestFileDetailsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListGitMergeRequestFileDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestFileDetailsResponseBody</p>
     */
    public static class SourceFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthorEmail")
        private String authorEmail;

        @com.aliyun.core.annotation.NameInMap("AuthorName")
        private String authorName;

        @com.aliyun.core.annotation.NameInMap("CommitId")
        private String commitId;

        @com.aliyun.core.annotation.NameInMap("CommitMessage")
        private String commitMessage;

        @com.aliyun.core.annotation.NameInMap("CommittedTime")
        private Long committedTime;

        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Spec")
        private String spec;

        private SourceFile(Builder builder) {
            this.authorEmail = builder.authorEmail;
            this.authorName = builder.authorName;
            this.commitId = builder.commitId;
            this.commitMessage = builder.commitMessage;
            this.committedTime = builder.committedTime;
            this.content = builder.content;
            this.path = builder.path;
            this.spec = builder.spec;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SourceFile create() {
            return builder().build();
        }

        /**
         * @return authorEmail
         */
        public String getAuthorEmail() {
            return this.authorEmail;
        }

        /**
         * @return authorName
         */
        public String getAuthorName() {
            return this.authorName;
        }

        /**
         * @return commitId
         */
        public String getCommitId() {
            return this.commitId;
        }

        /**
         * @return commitMessage
         */
        public String getCommitMessage() {
            return this.commitMessage;
        }

        /**
         * @return committedTime
         */
        public Long getCommittedTime() {
            return this.committedTime;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        public static final class Builder {
            private String authorEmail; 
            private String authorName; 
            private String commitId; 
            private String commitMessage; 
            private Long committedTime; 
            private String content; 
            private String path; 
            private String spec; 

            private Builder() {
            } 

            private Builder(SourceFile model) {
                this.authorEmail = model.authorEmail;
                this.authorName = model.authorName;
                this.commitId = model.commitId;
                this.commitMessage = model.commitMessage;
                this.committedTime = model.committedTime;
                this.content = model.content;
                this.path = model.path;
                this.spec = model.spec;
            } 

            /**
             * <p>The email address of the author.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder authorEmail(String authorEmail) {
                this.authorEmail = authorEmail;
                return this;
            }

            /**
             * <p>The name of the author.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder authorName(String authorName) {
                this.authorName = authorName;
                return this;
            }

            /**
             * <p>The ID of the last commit that modified the file.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder commitId(String commitId) {
                this.commitId = commitId;
                return this;
            }

            /**
             * <p>The commit message.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder commitMessage(String commitMessage) {
                this.commitMessage = commitMessage;
                return this;
            }

            /**
             * <p>The commit time in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder committedTime(Long committedTime) {
                this.committedTime = committedTime;
                return this;
            }

            /**
             * <p>The script content. This value may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The path of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The FlowSpec JSON text.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            public SourceFile build() {
                return new SourceFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGitMergeRequestFileDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestFileDetailsResponseBody</p>
     */
    public static class TargetFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthorEmail")
        private String authorEmail;

        @com.aliyun.core.annotation.NameInMap("AuthorName")
        private String authorName;

        @com.aliyun.core.annotation.NameInMap("CommitId")
        private String commitId;

        @com.aliyun.core.annotation.NameInMap("CommitMessage")
        private String commitMessage;

        @com.aliyun.core.annotation.NameInMap("CommittedTime")
        private Long committedTime;

        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Spec")
        private String spec;

        private TargetFile(Builder builder) {
            this.authorEmail = builder.authorEmail;
            this.authorName = builder.authorName;
            this.commitId = builder.commitId;
            this.commitMessage = builder.commitMessage;
            this.committedTime = builder.committedTime;
            this.content = builder.content;
            this.path = builder.path;
            this.spec = builder.spec;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetFile create() {
            return builder().build();
        }

        /**
         * @return authorEmail
         */
        public String getAuthorEmail() {
            return this.authorEmail;
        }

        /**
         * @return authorName
         */
        public String getAuthorName() {
            return this.authorName;
        }

        /**
         * @return commitId
         */
        public String getCommitId() {
            return this.commitId;
        }

        /**
         * @return commitMessage
         */
        public String getCommitMessage() {
            return this.commitMessage;
        }

        /**
         * @return committedTime
         */
        public Long getCommittedTime() {
            return this.committedTime;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        public static final class Builder {
            private String authorEmail; 
            private String authorName; 
            private String commitId; 
            private String commitMessage; 
            private Long committedTime; 
            private String content; 
            private String path; 
            private String spec; 

            private Builder() {
            } 

            private Builder(TargetFile model) {
                this.authorEmail = model.authorEmail;
                this.authorName = model.authorName;
                this.commitId = model.commitId;
                this.commitMessage = model.commitMessage;
                this.committedTime = model.committedTime;
                this.content = model.content;
                this.path = model.path;
                this.spec = model.spec;
            } 

            /**
             * <p>The email address of the author.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder authorEmail(String authorEmail) {
                this.authorEmail = authorEmail;
                return this;
            }

            /**
             * <p>The name of the author.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder authorName(String authorName) {
                this.authorName = authorName;
                return this;
            }

            /**
             * <p>The ID of the last commit that modified the file.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder commitId(String commitId) {
                this.commitId = commitId;
                return this;
            }

            /**
             * <p>The commit message.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder commitMessage(String commitMessage) {
                this.commitMessage = commitMessage;
                return this;
            }

            /**
             * <p>The commit time in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder committedTime(Long committedTime) {
                this.committedTime = committedTime;
                return this;
            }

            /**
             * <p>The script content. This value may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The path of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The FlowSpec JSON text.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            public TargetFile build() {
                return new TargetFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGitMergeRequestFileDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestFileDetailsResponseBody</p>
     */
    public static class FileDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LogicalName")
        private String logicalName;

        @com.aliyun.core.annotation.NameInMap("ObjectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("SourceFile")
        private SourceFile sourceFile;

        @com.aliyun.core.annotation.NameInMap("TargetFile")
        private TargetFile targetFile;

        private FileDetails(Builder builder) {
            this.logicalName = builder.logicalName;
            this.objectId = builder.objectId;
            this.sourceFile = builder.sourceFile;
            this.targetFile = builder.targetFile;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileDetails create() {
            return builder().build();
        }

        /**
         * @return logicalName
         */
        public String getLogicalName() {
            return this.logicalName;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return sourceFile
         */
        public SourceFile getSourceFile() {
            return this.sourceFile;
        }

        /**
         * @return targetFile
         */
        public TargetFile getTargetFile() {
            return this.targetFile;
        }

        public static final class Builder {
            private String logicalName; 
            private String objectId; 
            private SourceFile sourceFile; 
            private TargetFile targetFile; 

            private Builder() {
            } 

            private Builder(FileDetails model) {
                this.logicalName = model.logicalName;
                this.objectId = model.objectId;
                this.sourceFile = model.sourceFile;
                this.targetFile = model.targetFile;
            } 

            /**
             * <p>The logical identifier of the object.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder logicalName(String logicalName) {
                this.logicalName = logicalName;
                return this;
            }

            /**
             * <p>The UUID of the object. This value may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The source file. This value is empty when the file is deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder sourceFile(SourceFile sourceFile) {
                this.sourceFile = sourceFile;
                return this;
            }

            /**
             * <p>The target file. This value is empty when the file is newly added.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder targetFile(TargetFile targetFile) {
                this.targetFile = targetFile;
                return this;
            }

            public FileDetails build() {
                return new FileDetails(this);
            } 

        } 

    }
}
